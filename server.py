"""
Local preview server for 2BL23CS178-UserPreferenceSaver.
Simulates PreferenceServlet so you can see the full app working locally.
Run: python server.py   then open http://localhost:8000/index.html
"""
from http.server import HTTPServer, BaseHTTPRequestHandler
from urllib.parse import parse_qs
import os, uuid

WEBROOT = os.path.join(os.path.dirname(os.path.abspath(__file__)), "WebContent")
store = {}  # simple session store

class AppHandler(BaseHTTPRequestHandler):

    def do_GET(self):
        p = self.path.strip("/")
        if p in ("", "index.html"):
            self._serve_file(os.path.join(WEBROOT, "index.html"))
        else:
            self.send_response(404)
            self.end_headers()

    def do_POST(self):
        if "/PreferenceServlet" not in self.path:
            self.send_response(404); self.end_headers(); return

        body = self.rfile.read(int(self.headers.get("Content-Length", 0))).decode()
        params = parse_qs(body)
        bg = params.get("bgColor", [None])[0]
        fs = params.get("fontSize", [None])[0]

        if not bg or not bg.strip() or not fs or not fs.strip():
            self._send_html(self._error_html()); return

        store["bgColor"] = bg
        store["fontSize"] = fs
        sid = store.get("sid", uuid.uuid4().hex[:24])
        store["sid"] = sid

        sz_map = {"Small": "14px", "Large": "22px"}
        css_sz = sz_map.get(fs, "17px")
        self._send_html(self._result_html(bg, fs, css_sz, sid))

    # ---- helpers ----
    def _serve_file(self, path):
        self.send_response(200)
        self.send_header("Content-Type", "text/html; charset=utf-8")
        self.end_headers()
        with open(path, "rb") as f: self.wfile.write(f.read())

    def _send_html(self, html):
        self.send_response(200)
        self.send_header("Content-Type", "text/html; charset=utf-8")
        self.end_headers()
        self.wfile.write(html.encode())

    def _error_html(self):
        return """<!DOCTYPE html><html lang='en'><head><meta charset='UTF-8'>
<meta name='viewport' content='width=device-width,initial-scale=1.0'>
<title>Input Error</title><style>
*{margin:0;padding:0;box-sizing:border-box}
body{font-family:'Segoe UI',Tahoma,Geneva,Verdana,sans-serif;background:#fff0f0;
display:flex;justify-content:center;align-items:center;min-height:100vh}
.err-box{background:#fff;padding:38px 44px;border-radius:14px;
box-shadow:0 4px 18px rgba(0,0,0,.09);width:430px;max-width:92%;text-align:center}
.err-box h2{color:#dc3545;font-size:20px;margin-bottom:12px}
.err-box p{color:#555;font-size:14px;margin-bottom:22px;line-height:1.5}
.go-back{display:inline-block;padding:11px 26px;background:#6c63ff;color:#fff;
text-decoration:none;border-radius:8px;font-weight:600;font-size:14px}
.go-back:hover{background:#5a52d5}
</style></head><body><div class='err-box'>
<h2>&#9888; Missing Selection</h2>
<p>Please go back and select both a background colour and a font size.</p>
<a href='index.html' class='go-back'>Back to Preferences Form</a>
</div></body></html>"""

    def _result_html(self, color, size, css_sz, sid):
        return f"""<!DOCTYPE html><html lang='en'><head><meta charset='UTF-8'>
<meta name='viewport' content='width=device-width,initial-scale=1.0'>
<title>Preferences Saved</title><style>
*{{margin:0;padding:0;box-sizing:border-box}}
body{{font-family:'Segoe UI',Tahoma,Geneva,Verdana,sans-serif;
background-color:{color};font-size:{css_sz};
display:flex;justify-content:center;align-items:center;min-height:100vh}}
.card{{background:rgba(255,255,255,.93);padding:40px 46px;border-radius:16px;
box-shadow:0 4px 22px rgba(0,0,0,.1);width:470px;max-width:92%;text-align:center}}
.card h2{{color:#27ae60;margin-bottom:8px;font-size:1.4em}}
.card .sub{{color:#2d3436;margin-bottom:24px;font-size:.9em}}
.info-table{{width:100%;border-collapse:collapse;margin-bottom:26px}}
.info-table th,.info-table td{{padding:11px 14px;text-align:left;
border-bottom:1px solid #e9ecef;font-size:.95em}}
.info-table th{{color:#6c757d;font-weight:600;width:52%}}
.info-table td{{color:#1a1a2e;font-weight:500}}
.back-btn{{display:inline-block;padding:11px 28px;background:#6c63ff;color:#fff;
text-decoration:none;border-radius:8px;font-weight:600;font-size:.85em}}
.back-btn:hover{{background:#5a52d5}}
</style></head><body><div class='card'>
<h2>&#10004; Preferences Saved Successfully</h2>
<p class='sub'>Your chosen styling is now applied to this page.</p>
<table class='info-table'>
<tr><th>Background Colour</th><td>{color}</td></tr>
<tr><th>Font Size</th><td>{size} ({css_sz})</td></tr>
<tr><th>Session ID</th><td style='font-size:.75em;word-break:break-all'>{sid}</td></tr>
</table>
<a href='index.html' class='back-btn'>Back to Preferences Form</a>
</div></body></html>"""

    def log_message(self, fmt, *a): pass

if __name__ == "__main__":
    srv = HTTPServer(("localhost", 8000), AppHandler)
    print("Running at http://localhost:8000/index.html")
    srv.serve_forever()
