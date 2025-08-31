package com.ias;

import java.util.ArrayList;

import com.ias.TutorialOne.travel.TravelFacade;
import com.ias.TutorialOne.travel.models.Travel;
import com.ias.abstractfactory.models.factories.FactoryProducer;
import com.ias.abstractfactory.models.types.ColorType;
import com.ias.abstractfactory.models.types.FactoryType;
import com.ias.abstractfactory.models.types.ShapeType;
import com.ias.decorator.models.coffee.DarkRoast;
import com.ias.decorator.models.coffee.Decaf;
import com.ias.decorator.models.coffee.Espresso;
import com.ias.decorator.models.condiments.Milk;
import com.ias.decorator.models.condiments.Mocha;
import com.ias.di.models.DIExternalAPISaver;
import com.ias.di.models.DIFileSaver;
import com.ias.di.models.ReportGenerator;
import com.ias.di.models.DISaver;
import com.ias.abstractfactory.models.Color;
import com.ias.abstractfactory.models.Shape;
import com.ias.abstractfactory.models.factories.AbstractFactory;
import com.ias.factory.LoggerTest;
import com.ias.isp.models.HumanWorker;
import com.ias.isp.models.Manager;
import com.ias.isp.models.RobotWorker;
import com.ias.lsp.models.LSPRectangle;
import com.ias.lsp.models.LSPSquare;
import com.ias.statepattern.EditorType;
import com.ias.statepattern.HTMLEditor;
import com.ias.statepattern.remotecontrol.RemoteController;
import com.ias.statepattern.remotecontrol.RemoteMode;
import com.ias.statepattern.strategy.SortHandler;
import com.ias.statepattern.strategy.algorithms.BinomialSort;
import com.ias.statepattern.strategy.tutorial.PaymentHandler;
import com.ias.templatepattern.CaffeineBeverage;
import com.ias.templatepattern.NewCoffee;
import com.ias.templatepattern.NewTea;
import com.ias.lsp.models.LSPShape;
import com.ias.decorator.models.Beverage;
import com.ias.decorator.models.DrinkSize;

public class App 
{
    public static void main(String[] args) {
        // tutorialOne();
        // tutorialTwo();
        // factoryTutorial();
        // abstractFactoryTutorial();
        // LSPTestTutorial();
        // decoratorSample();
        // ispSample();
        // statePatternSample();
        // remoteControllerSample();    
        // templatePatternSample();    
        diSample();    
    }

    public static void tutorialOne() {
        TravelFacade travelFacade = new TravelFacade();
        java.util.Date fromDate = new java.util.Date();

        long sevenDaysLater = fromDate.getTime() + (1000 * 60 * 60 * 24 * 7);
        java.util.Date toDate = new java.util.Date(sevenDaysLater);

        ArrayList<Travel> hotels = travelFacade.getHotelAndFlight(fromDate, toDate);    
        ArrayList<Travel> trains = travelFacade.getTrainAndFlight(fromDate, toDate);
        System.out.println("Hotels: " + hotels);
        System.out.println("Trains: " + trains);
    }

    public static void tutorialTwo() {
        
    }

    public static void factoryTutorial() {
        LoggerTest.run();
    }

    public static void abstractFactoryTutorial() {
        AbstractFactory shapeFactory = FactoryProducer.getFactory(FactoryType.SHAPE);
        Shape shape = shapeFactory.getShape(ShapeType.CIRCLE);
        shape.draw();

        AbstractFactory colorFactory = FactoryProducer.getFactory(FactoryType.COLOR);
        Color color = colorFactory.getColor(ColorType.BLUE);
        color.fill();
    }

    public static void LSPTestTutorial() {
        LSPShape square = new LSPSquare(5);
        ((LSPSquare) square).setSide(3);
        System.out.println(square.getArea());

        LSPShape rectangle = new LSPRectangle(5, 10);
        ((LSPRectangle) rectangle).setWidth(3);
        System.out.println(rectangle.getArea());
    }

    public static void decoratorSample() {
        Beverage darkRoast = new DarkRoast();
        System.out.println("Description: " + darkRoast.getDescription() + "\nCost: " + darkRoast.cost());
        
        Beverage decaf = new Decaf();
        decaf = new Milk(decaf);
        decaf = new Milk(decaf);
        System.out.println("Description: " + decaf.getDescription() + "\nCost: " + decaf.cost());
        
        Beverage espresso = new Espresso();
        espresso.setSize(DrinkSize.VENTI);
        espresso = new Mocha(espresso);
        System.out.println("Description: " + espresso.getDescription() + "\nCost: " + espresso.cost());
        espresso.setSize(DrinkSize.GRANDE);
        System.out.println("Description: " + espresso.getDescription() + "\nCost: " + espresso.cost());
    }

    public static void ispSample() {
        HumanWorker human = new HumanWorker();
        RobotWorker robot = new RobotWorker();

        Manager manager = new Manager();
        manager.setWorker(human);
        manager.setChargeHandler(robot);
        manager.manageWorker();
        manager.manageChargeHandler();
    }

    public static void statePatternSample() {
        HTMLEditor preview = new HTMLEditor();
        preview.setHtmlEditorState(EditorType.PREVIEW);
        preview.handle();

        HTMLEditor htmlView = new HTMLEditor();
        htmlView.setHtmlEditorState(EditorType.HTML_VIEW);
        htmlView.handle();
    }

    public static void remoteControllerSample() {
        RemoteController remote = new RemoteController();
        remote.setMode(RemoteMode.TV);
        System.out.println(remote.toString());
        
        remote.togglePower();
        remote.volumeUp();
        System.out.println(remote.toString());
        
        remote.setMode(RemoteMode.DVD);
        System.out.println(remote.toString());
    }

    public static void strategySample() {
        SortHandler<Integer> sh = new SortHandler<Integer>();
        sh.setStrategy(new BinomialSort<Integer>());
    }

    public static void templatePatternSample() {
        CaffeineBeverage tea = new NewTea();
        CaffeineBeverage coffee = new NewCoffee();
        
        tea.setWantsCondiments(false);
        tea.prepareRecipe();

        coffee.prepareRecipe();
    }

    public static void paymentProcessing() {
        // PaymentHandler handler = new PaymentHandler();
    }

    public static void diSample() {
        DISaver apiSaver = new DIExternalAPISaver();
        ReportGenerator reportGenerator = new ReportGenerator(apiSaver);
        reportGenerator.generateAndSave("CONTENT");
    }
}
