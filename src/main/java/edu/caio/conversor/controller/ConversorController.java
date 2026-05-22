package edu.caio.conversor.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.caio.conversor.NumberConverter;
import edu.caio.conversor.TemperatureOperator;
import edu.caio.conversor.exceptions.UnsupportedTemperatureTargetException;

@RestController
@RequestMapping("/conversor")
public class ConversorController {

    private TemperatureOperator operator = new TemperatureOperator();

    @GetMapping("/celsiusParaKelvin/{temperatura}")
    public double celsiusParaKelvin(@PathVariable(value = "temperatura") String temperatura) throws Exception {
        if (!NumberConverter.isNumeric(temperatura)) {
            throw new UnsupportedTemperatureTargetException("Por favor, informe um valor numérico válido.");
        }
        return operator.celsiusToKelvin(NumberConverter.convertToDouble(temperatura));
    }

    @GetMapping("/celsiusParaFahrenheit/{temperatura}")
    public double celsiusParaFahrenheit(@PathVariable(value = "temperatura") String temperatura) throws Exception {
        if (!NumberConverter.isNumeric(temperatura)) {
            throw new UnsupportedTemperatureTargetException("Por favor, informe um valor numérico válido.");
        }
        return operator.celsiusToFahrenheit(NumberConverter.convertToDouble(temperatura));
    }

    @GetMapping("/kelvinParaCelsius/{temperatura}")
    public double kelvinParaCelsius(@PathVariable(value = "temperatura") String temperatura) throws Exception {
        if (!NumberConverter.isNumeric(temperatura)) {
            throw new UnsupportedTemperatureTargetException("Por favor, informe um valor numérico válido.");
        }
        return operator.kelvinToCelsius(NumberConverter.convertToDouble(temperatura));
    }

    @GetMapping("/kelvinParaFahrenheit/{temperatura}")
    public double kelvinParaFahrenheit(@PathVariable(value = "temperatura") String temperatura) throws Exception {
        if (!NumberConverter.isNumeric(temperatura)) {
            throw new UnsupportedTemperatureTargetException("Por favor, informe um valor numérico válido.");
        }
        return operator.kelvinToFahrenheit(NumberConverter.convertToDouble(temperatura));
    }

    @GetMapping("/fahrenheitParaCelsius/{temperatura}")
    public double fahrenheitParaCelsius(@PathVariable(value = "temperatura") String temperatura) throws Exception {
        if (!NumberConverter.isNumeric(temperatura)) {
            throw new UnsupportedTemperatureTargetException("Por favor, informe um valor numérico válido.");
        }
        return operator.fahrenheitToCelsius(NumberConverter.convertToDouble(temperatura));
    }

    @GetMapping("/fahrenheitParaKelvin/{temperatura}")
    public double fahrenheitParaKelvin(@PathVariable(value = "temperatura") String temperatura) throws Exception {
        if (!NumberConverter.isNumeric(temperatura)) {
            throw new UnsupportedTemperatureTargetException("Por favor, informe um valor numérico válido.");
        }
        return operator.fahrenheitToKelvin(NumberConverter.convertToDouble(temperatura));
    }
}
