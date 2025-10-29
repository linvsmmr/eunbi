package com.marondal.servlet.test;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/servlet/test10")
public class Test10Controller extends HttpServlet {

    private final Map<String, String> userMap = new HashMap<String, String>() {
        {
            put("id", "hagulu");
            put("password", "asdf");
            put("name", "김인규");
        }
    };

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();


        String inputId = request.getParameter("id");
        String inputPw = request.getParameter("password");

        out.println("<html>");
        out.println("<head><title>로그인 정보</title></head>\n");
        out.println("<body>\n");

        // 입력한 정보와 map의 값 비교
        if (inputId.equals(userMap.get("id")) && inputPw.equals(userMap.get("password"))) {
            out.println("   <h2>" + userMap.get("name") + "님 환영합니다!</h2>\n");
        } else if (!inputId.equals(userMap.get("id"))) {
            out.println("   <h3>아이디가 일치하지 않습니다.</h3>\n");
        } else if (!inputPw.equals(userMap.get("password"))) {
            out.println("   <h3>비밀번호가 일치하지 않습니다.</h3>\n");
        }

        out.println("</body>");
        out.println("</html>");
    }
}