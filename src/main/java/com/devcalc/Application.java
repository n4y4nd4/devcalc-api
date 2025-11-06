package com.devcalc;

import io.javalin.Javalin;

public class Application {

    private static final CalculatorService service = new CalculatorService();
    private static final int PORT = 7000;

    public static void main(String[] args) {
        Javalin app = Javalin.create()
            .start(PORT);

        // Função utilitária para extrair parâmetros
        app.before(ctx -> {
            ctx.attribute("a", Double.parseDouble(ctx.queryParam("a")));
            ctx.attribute("b", Double.parseDouble(ctx.queryParam("b")));
        });

        // Endpoint GET /add?a=10&b=5
        app.get("/add", ctx -> {
            double result = service.add(ctx.attribute("a"), ctx.attribute("b"));
            ctx.result(String.valueOf(result));
        });

        // Endpoint GET /subtract?a=10&b=5
        app.get("/subtract", ctx -> {
            double result = service.subtract(ctx.attribute("a"), ctx.attribute("b"));
            ctx.result(String.valueOf(result));
        });

        // Endpoint GET /multiply?a=10&b=5
        app.get("/multiply", ctx -> {
            double result = service.multiply(ctx.attribute("a"), ctx.attribute("b"));
            ctx.result(String.valueOf(result));
        });

        // Endpoint GET /divide?a=10&b=5
        app.get("/divide", ctx -> {
            try {
                double result = service.divide(ctx.attribute("a"), ctx.attribute("b"));
                ctx.result(String.valueOf(result));
            } catch (IllegalArgumentException e) {
                ctx.status(400).result(e.getMessage());
            }
        });

        System.out.println("DevCalc API rodando na porta " + PORT);
    }
}