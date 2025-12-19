/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import javax.swing.JFrame;

public class NavegacaoController {
   public static void irPara(JFrame telaAtual, JFrame proximaTela) {
        proximaTela.setVisible(true);
        telaAtual.dispose();
   }
} 

