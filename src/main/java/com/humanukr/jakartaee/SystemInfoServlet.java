package com.humanukr.jakartaee;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.management.ManagementFactory;
import java.lang.management.OperatingSystemMXBean;

@WebServlet(name = "systemInfoServlet", value = "/sysinfo")
public class SystemInfoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html; charset=UTF-8");
        
        Runtime runtime = Runtime.getRuntime();
        OperatingSystemMXBean osBean = ManagementFactory.getOperatingSystemMXBean();

        long mb = 1024 * 1024;
        long totalMemory = runtime.totalMemory() / mb;
        long freeMemory = runtime.freeMemory() / mb;
        long maxMemory = runtime.maxMemory() / mb;

        try (PrintWriter out = response.getWriter()) {
            out.println("<html><body>");
            out.println("<h2>Деталі системи (Сервер)</h2>");
            out.println("<ul>");
            out.println("<li><b>Операційна система:</b> " + osBean.getName() + " " + osBean.getVersion() + " (" + osBean.getArch() + ")</li>");
            out.println("<li><b>Кількість логічних ядер процесора:</b> " + osBean.getAvailableProcessors() + "</li>");
            out.println("<li><b>Виділена пам'ять JVM:</b> " + totalMemory + " MB</li>");
            out.println("<li><b>Вільна пам'ять JVM:</b> " + freeMemory + " MB</li>");
            out.println("<li><b>Максимальна пам'ять JVM:</b> " + maxMemory + " MB</li>");
            out.println("</ul>");
            out.println("</body></html>");
        }
    }
}