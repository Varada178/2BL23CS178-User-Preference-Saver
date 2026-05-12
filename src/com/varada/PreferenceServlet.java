package com.varada;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * PreferenceServlet handles the user preference form submission.
 * It reads background colour and font size from the form,
 * stores them in an HttpSession, and renders a styled result page.
 *
 * @author Varada Hakkapakki (2BL23CS178)
 */
public class PreferenceServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    /**
     * Handles POST requests from the preference form.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set response type to HTML
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // Read the form parameters
        String bgColor = request.getParameter("bgColor");
        String fontSize = request.getParameter("fontSize");

        // ---- Input Validation ----
        if (bgColor == null || bgColor.trim().isEmpty()
                || fontSize == null || fontSize.trim().isEmpty()) {

            // Show a friendly error page when fields are missing
            out.println("<!DOCTYPE html>");
            out.println("<html lang='en'>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<title>Input Error</title>");
            out.println("<style>");
            out.println("* { margin:0; padding:0; box-sizing:border-box; }");
            out.println("body { font-family:'Segoe UI',Tahoma,Geneva,Verdana,sans-serif;");
            out.println("  background-color:#fff0f0; display:flex; justify-content:center;");
            out.println("  align-items:center; min-height:100vh; }");
            out.println(".err-box { background:#fff; padding:38px 44px; border-radius:14px;");
            out.println("  box-shadow:0 4px 18px rgba(0,0,0,0.09); width:430px;");
            out.println("  max-width:92%; text-align:center; }");
            out.println(".err-box h2 { color:#dc3545; font-size:20px; margin-bottom:12px; }");
            out.println(".err-box p { color:#555; font-size:14px; margin-bottom:22px; line-height:1.5; }");
            out.println(".go-back { display:inline-block; padding:11px 26px; background:#6c63ff;");
            out.println("  color:#fff; text-decoration:none; border-radius:8px;");
            out.println("  font-weight:600; font-size:14px; transition:background 0.2s; }");
            out.println(".go-back:hover { background:#5a52d5; }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='err-box'>");
            out.println("  <h2>&#9888; Missing Selection</h2>");
            out.println("  <p>Please go back and select both a background colour and a font size.</p>");
            out.println("  <a href='index.html' class='go-back'>Back to Preferences Form</a>");
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
            out.close();
            return; // stop further processing
        }

        // ---- Create or retrieve the HttpSession ----
        HttpSession session = request.getSession(true);

        // Store preferences in session
        session.setAttribute("bgColor", bgColor);
        session.setAttribute("fontSize", fontSize);

        // Retrieve saved values from session to confirm they were stored
        String savedColor = (String) session.getAttribute("bgColor");
        String savedSize  = (String) session.getAttribute("fontSize");

        // Fallback defaults when session is empty
        if (savedColor == null || savedColor.trim().isEmpty()) {
            savedColor = "White";
        }
        if (savedSize == null || savedSize.trim().isEmpty()) {
            savedSize = "Medium";
        }

        // Convert the size label to a CSS pixel value
        String cssFontSize;
        switch (savedSize) {
            case "Small":
                cssFontSize = "14px";
                break;
            case "Large":
                cssFontSize = "22px";
                break;
            default:          // Medium or anything unexpected
                cssFontSize = "17px";
                break;
        }

        // ---- Build the response HTML with dynamic inline styling ----
        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Preferences Saved</title>");
        out.println("<style>");
        out.println("* { margin:0; padding:0; box-sizing:border-box; }");

        // Dynamic background colour and font size applied here
        out.println("body { font-family:'Segoe UI',Tahoma,Geneva,Verdana,sans-serif;");
        out.println("  background-color:" + savedColor + ";");
        out.println("  font-size:" + cssFontSize + ";");
        out.println("  display:flex; justify-content:center; align-items:center;");
        out.println("  min-height:100vh; }");

        out.println(".card { background:rgba(255,255,255,0.93); padding:40px 46px;");
        out.println("  border-radius:16px; box-shadow:0 4px 22px rgba(0,0,0,0.1);");
        out.println("  width:470px; max-width:92%; text-align:center; }");
        out.println(".card h2 { color:#27ae60; margin-bottom:8px; font-size:1.4em; }");
        out.println(".card .sub { color:#2d3436; margin-bottom:24px; font-size:0.9em; }");
        out.println(".info-table { width:100%; border-collapse:collapse; margin-bottom:26px; }");
        out.println(".info-table th,.info-table td { padding:11px 14px; text-align:left;");
        out.println("  border-bottom:1px solid #e9ecef; font-size:0.95em; }");
        out.println(".info-table th { color:#6c757d; font-weight:600; width:52%; }");
        out.println(".info-table td { color:#1a1a2e; font-weight:500; }");
        out.println(".back-btn { display:inline-block; padding:11px 28px; background:#6c63ff;");
        out.println("  color:#fff; text-decoration:none; border-radius:8px;");
        out.println("  font-weight:600; font-size:0.85em; transition:background 0.2s; }");
        out.println(".back-btn:hover { background:#5a52d5; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");

        out.println("<div class='card'>");

        // Success message
        out.println("  <h2>&#10004; Preferences Saved Successfully</h2>");
        out.println("  <p class='sub'>Your chosen styling is now applied to this page.</p>");

        // Table displaying saved values
        out.println("  <table class='info-table'>");
        out.println("    <tr><th>Background Colour</th><td>" + savedColor + "</td></tr>");
        out.println("    <tr><th>Font Size</th><td>" + savedSize + " (" + cssFontSize + ")</td></tr>");
        out.println("    <tr><th>Session ID</th><td style='font-size:0.75em;word-break:break-all'>"
                + session.getId() + "</td></tr>");
        out.println("  </table>");

        // Navigation link back to the form
        out.println("  <a href='index.html' class='back-btn'>Back to Preferences Form</a>");

        out.println("</div>");
        out.println("</body>");
        out.println("</html>");

        out.close();
    }
}
