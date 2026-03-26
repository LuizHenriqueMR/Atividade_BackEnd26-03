package com.seuprojeto.calculadora.controller;

import com.seuprojeto.calculadora.service.MathService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/math")
public class MathController {

    private final MathService mathService;

    public MathController(MathService mathService) {
        this.mathService = mathService;
    }

    @GetMapping("/soma/{n1}/{n2}")
    public double soma(@PathVariable String n1, @PathVariable String n2) {
        return mathService.soma(n1, n2);
    }

    @GetMapping("/subtracao/{n1}/{n2}")
    public double subtracao(@PathVariable String n1, @PathVariable String n2) {
        return mathService.subtracao(n1, n2);
    }

    @GetMapping("/multiplicacao/{n1}/{n2}")
    public double multiplicacao(@PathVariable String n1, @PathVariable String n2) {
        return mathService.multiplicacao(n1, n2);
    }

    @GetMapping("/divisao/{n1}/{n2}")
    public double divisao(@PathVariable String n1, @PathVariable String n2) {
        return mathService.divisao(n1, n2);
    }

    @GetMapping("/raizquadrada/{n}")
    public double raizQuadrada(@PathVariable String n) {
        return mathService.raizQuadrada(n);
    }

    @GetMapping("/raizcubica/{n}")
    public double raizCubica(@PathVariable String n) {
        return mathService.raizCubica(n);
    }

    @GetMapping("/potencia/{base}/{expoente}")
    public double potencia(@PathVariable String base, @PathVariable String expoente) {
        return mathService.potencia(base, expoente);
    }

    @GetMapping("/binario/{n}")
    public String binario(@PathVariable String n) {
        return mathService.binario(n);
    }

    @GetMapping("/potenciade10/{expoente}")
    public double potenciaDe10(@PathVariable String expoente) {
        return mathService.potenciaDe10(expoente);
    }

    @GetMapping("/fatorial/{n}")
    public long fatorial(@PathVariable String n) {
        return mathService.fatorial(n);
    }

    @GetMapping("/pi")
    public double pi() {
        return mathService.pi();
    }
}
