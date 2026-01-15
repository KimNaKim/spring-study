package com.example.demo;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * HttpServlet => Socket서버에 http 프로토콜이 적용된 클래스
 * servlet = 자바가 소켓에 http 프로토콜을 자동으로 적용되게 만들어 둔 클래스
 */
@WebServlet("*.do")
public class MyServlet extends HttpServlet{

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("Hello, World!");
        resp.setHeader("Content-Type", "text/plain");
        PrintWriter out = resp.getWriter();
        out.println("<h1>Hello, World!</h1>");
    }    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("post ===");
        PrintWriter out = resp.getWriter();
        out.println("<h1>Hello, World!</h1>");
    }

    //두가지 외에도 재정의할 수 있는 메서드 - doPut/doDelete
    // @Override
    // protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    //     // TODO Auto-generated method stub
    //     super.doPut(req, resp);
    // }
    // @Override
    // protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    //     // TODO Auto-generated method stub
    //     super.doDelete(req, resp);
    // }

}
