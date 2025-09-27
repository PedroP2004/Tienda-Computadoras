/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package TiendaComputadoras;

/**
 *
 * @author Salvador
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Controlador ctrl = new Controlador();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- TIENDA DE TELÉFONOS ---");
            System.out.println("1. Agregar Producto");
            System.out.println("2. Listar Productos");
            System.out.println("3. Modificar Producto");
            System.out.println("4. Eliminar Producto");
            System.out.println("5. Agregar Cliente");
            System.out.println("6. Listar Clientes");
            System.out.println("7. Modificar Cliente");
            System.out.println("8. Eliminar Cliente");
            System.out.println("9. Exportar datos");
            System.out.println("0. Salir");
            System.out.print("Ingrese opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch(opcion) {
                case 1:
                    System.out.print("Tipo (1=Computadora,2=Accesorio): ");
                    int tipo = sc.nextInt(); sc.nextLine();
                    System.out.print("ID: "); int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Marca: "); String marca = sc.nextLine();
                    System.out.print("Modelo: "); String modelo = sc.nextLine();
                    System.out.print("Precio: "); double precio = sc.nextDouble(); sc.nextLine();
                    System.out.print("Stock: "); int stock = sc.nextInt(); sc.nextLine();
                    if (tipo == 1) {
                        System.out.print("Almacenamiento(GB): "); int alm = sc.nextInt(); sc.nextLine();
                        System.out.print("RAM(GB): "); int ram = sc.nextInt(); sc.nextLine();
                        System.out.print("SO: "); String so = sc.nextLine();
                        ctrl.agregarProducto(new Computadora(id, marca, modelo, precio, stock, alm, ram, so));
                    } else {
                        System.out.print("Tipo de accesorio: "); String tipAcc = sc.nextLine();
                        System.out.print("Compatible con: "); String comp = sc.nextLine();
                        ctrl.agregarProducto(new Accesorio(id, marca, modelo, precio, stock, tipAcc, comp));
                    }
                    break;

                case 2:
                    ctrl.listarProductos();
                    break;

                case 3:
                System.out.print("ID del producto a modificar: "); 
                int idMod = sc.nextInt(); sc.nextLine();

                // Buscar producto
                Producto prod = ctrl.buscarProducto(idMod);
                if (prod == null) {
                    System.out.println("Producto no encontrado.");
                    break;
                }

                int opcionMod;
                do {
                    System.out.println("\n--- MODIFICAR PRODUCTO ---");
                    System.out.println("1. Marca");
                    System.out.println("2. Modelo");
                    System.out.println("3. Precio");
                    System.out.println("4. Stock");

                    if (prod instanceof Computadora) {
                        System.out.println("5. Almacenamiento");
                        System.out.println("6. RAM");
                        System.out.println("7. Sistema Operativo");
                    } else if (prod instanceof Accesorio) {
                        System.out.println("5. Tipo de accesorio");
                        System.out.println("6. Compatible con");
                    }

                    System.out.println("0. Terminar modificaciones");
                    System.out.print("Opción: ");
                    opcionMod = sc.nextInt(); sc.nextLine();

                    switch(opcionMod) {
                        case 1:
                            System.out.print("Nueva Marca: ");
                            prod.setMarca(sc.nextLine());
                            break;
                        case 2:
                            System.out.print("Nuevo Modelo: ");
                            prod.setModelo(sc.nextLine());
                            break;
                        case 3:
                            System.out.print("Nuevo Precio: ");
                            prod.setPrecio(sc.nextDouble()); sc.nextLine();
                            break;
                        case 4:
                            System.out.print("Nuevo Stock: ");
                            prod.setStock(sc.nextInt()); sc.nextLine();
                            break;
                        case 5:
                            if (prod instanceof Computadora) {
                                System.out.print("Nuevo Almacenamiento: ");
                                ((Computadora) prod).setAlmacenamiento(sc.nextInt()); sc.nextLine();
                            } else if (prod instanceof Accesorio) {
                                System.out.print("Nuevo Tipo de accesorio: ");
                                ((Accesorio) prod).setTipo(sc.nextLine());
                            }
                            break;
                        case 6:
                            if (prod instanceof Computadora) {
                                System.out.print("Nueva RAM: ");
                                ((Computadora) prod).setRam(sc.nextInt()); sc.nextLine();
                            } else if (prod instanceof Accesorio) {
                                System.out.print("Nuevo Compatible con: ");
                                ((Accesorio) prod).setCompatibleCon(sc.nextLine());
                            }
                            break;
                        case 7:
                            if (prod instanceof Computadora) {
                                System.out.print("Nuevo Sistema Operativo: ");
                                ((Computadora) prod).setSistemaOperativo(sc.nextLine());
                            }
                            break;
                        case 0:
                            System.out.println("Modificación finalizada.");
                            break;
                        default:
                            System.out.println("Opción inválida.");
                    }

                    ctrl.guardarCambios(); // para sobrescribir archivo
                } while (opcionMod != 0);

                break;


                case 4:
                    System.out.print("ID del producto a eliminar: "); int idE = sc.nextInt(); sc.nextLine();
                    ctrl.eliminarProducto(idE);
                    break;

                case 5:
                    System.out.print("ID Cliente: "); int idC = sc.nextInt(); sc.nextLine();
                    System.out.print("Nombre: "); String nombreC = sc.nextLine();
                    System.out.print("Teléfono: "); String telC = sc.nextLine();
                    System.out.print("Email: "); String emailC = sc.nextLine();
                    ctrl.agregarCliente(new Cliente(idC, nombreC, telC, emailC));
                    break;

                case 6:
                    ctrl.listarClientes();
                    break;

                case 7:
                    System.out.print("ID del cliente a modificar: ");
                    int idCM = sc.nextInt(); sc.nextLine();

                    // Buscar cliente
                    Cliente cli = ctrl.buscarCliente(idCM);
                    if (cli == null) {
                        System.out.println("Cliente no encontrado.");
                        break;
                    }

                    int opcionCli;
                    do {
                        System.out.println("\n--- MODIFICAR CLIENTE ---");
                        System.out.println("1. Nombre");
                        System.out.println("2. Teléfono");
                        System.out.println("3. Email");
                        System.out.println("0. Terminar modificaciones");
                        System.out.print("Opción: ");
                        opcionCli = sc.nextInt(); sc.nextLine();

                        switch(opcionCli) {
                            case 1:
                                System.out.print("Nuevo Nombre: ");
                                cli.setNombre(sc.nextLine());
                                break;
                            case 2:
                                System.out.print("Nueva Computadora: ");
                                cli.setComputadora(sc.nextLine());
                                break;
                            case 3:
                                System.out.print("Nuevo Email: ");
                                cli.setEmail(sc.nextLine());
                                break;
                            case 0:
                                System.out.println("Modificación finalizada.");
                                break;
                            default:
                                System.out.println("Opción inválida.");
                        }

                        ctrl.guardarCambios(); // guarda cada modificación en el archivo
                    } while (opcionCli != 0);

                    break;


                case 8:
                    System.out.print("ID del cliente a eliminar: "); int idCE = sc.nextInt(); sc.nextLine();
                    ctrl.eliminarCliente(idCE);
                    break;
                    
                case 9:
                 Exportador.exportarTodo(ctrl.getProductos(), ctrl.getClientes());
                 break;
                 
                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while(opcion != 0);

        sc.close();
    }
}

