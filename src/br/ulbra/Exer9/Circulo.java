
package br.ulbra.Exer9;

import javax.swing.JOptionPane;


public class Circulo {
    private double raio;
    public Circulo(){
        this.raio = 1;
    }
    public Circulo(double raio){
         this.raio =raio;  
            }
    public void setRaio(double raio){
       this.raio=raio;
    }
    public double getRaio(){
        return raio;
    }
    public void calcularPerimetro(){
        JOptionPane.showMessageDialog(null,"O resultado do Perimetro é:"+(2*3.14*raio));
    }
    public void calcularArea(){
         JOptionPane.showConfirmDialog(null,"O resultado da area é:"+(2*3.14*raio*raio));
    }
    public void calcularDiametro(){
        JOptionPane.showConfirmDialog(null,"O resultado do Diametro é :"+(2*raio));
    }
          public String calcularP(){
              return "O perimetro é :"+(2*3.14*raio);
          }
          public String calcularA(){
              return "A area é :"+(2*raio*raio);
          }
          public String calcularD(){
               return "O diametro é :"+(2*raio*raio);
          }
    
    }




    

