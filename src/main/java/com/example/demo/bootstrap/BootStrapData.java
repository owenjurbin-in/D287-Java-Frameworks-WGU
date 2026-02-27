package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.InhousePartRepository;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;
    private final InhousePartRepository inhousePartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository, InhousePartRepository inhousePartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
        this.inhousePartRepository = inhousePartRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        if(partRepository.count()==0 && productRepository.count()==0){
            OutsourcedPart amdCPU = new OutsourcedPart();
            amdCPU.setCompanyName("Advanced Micro Devices");
            amdCPU.setName("AMD High-End CPU");
            amdCPU.setInv(21);
            amdCPU.setPrice(400.0);
            amdCPU.setMinInv(10);
            amdCPU.setMaxInv(200);
            outsourcedPartRepository.save(amdCPU);

            OutsourcedPart nvidiaGPU = new OutsourcedPart();
            nvidiaGPU.setCompanyName("NVIDIA");
            nvidiaGPU.setName("NVIDIA High-End GPU");
            nvidiaGPU.setInv(11);
            nvidiaGPU.setPrice(1600.0);
            nvidiaGPU.setMinInv(5);
            nvidiaGPU.setMaxInv(150);
            outsourcedPartRepository.save(nvidiaGPU);

            OutsourcedPart samsungSSD = new OutsourcedPart();
            samsungSSD.setCompanyName("Samsung");
            samsungSSD.setName("Samsung Solid-State-Drive");
            samsungSSD.setInv(29);
            samsungSSD.setPrice(240.0);
            samsungSSD.setMinInv(25);
            samsungSSD.setMaxInv(300);
            outsourcedPartRepository.save(samsungSSD);

            OutsourcedPart corsairRAM = new OutsourcedPart();
            corsairRAM.setCompanyName("Corsair");
            corsairRAM.setName("Corsair RAM");
            corsairRAM.setInv(78);
            corsairRAM.setPrice(250.0);
            corsairRAM.setMinInv(15);
            corsairRAM.setMaxInv(150);
            outsourcedPartRepository.save(corsairRAM);

            InhousePart customChassis = new InhousePart();
            customChassis.setName("Custom Chassis");
            customChassis.setInv(100);
            customChassis.setPrice(80.0);
            customChassis.setPartId(10001);
            customChassis.setMinInv(10);
            customChassis.setMaxInv(200);
            inhousePartRepository.save(customChassis);

            Product highEndGamingDesktop = new Product("High End Gaming Desktop", 3500.0, 7);
            productRepository.save(highEndGamingDesktop);

            Product entryGamingDesktop = new Product("Entry Gaming Desktop",  1200.0, 17);
            productRepository.save(entryGamingDesktop);

            Product budgetDesktop = new Product("Budget Desktop",  500.0, 32);
            productRepository.save(budgetDesktop);

            Product officeDesktop = new Product("Office Desktop",  850.0, 23);
            productRepository.save(officeDesktop);

            Product workstationDesktop = new Product("Work-End Desktop",  1300.0, 15);
            productRepository.save(workstationDesktop);

        }

       /*
        OutsourcedPart thePart=null;
        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            if(part.getName().equals("out test"))thePart=part;
        }

        System.out.println(thePart.getCompanyName());
        */
        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            System.out.println(part.getName()+" "+part.getCompanyName());
        }

        /*
        Product bicycle= new Product("bicycle",100.0,15);
        Product unicycle= new Product("unicycle",100.0,15);
        productRepository.save(bicycle);
        productRepository.save(unicycle);
        */

        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products"+productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts"+partRepository.count());
        System.out.println(partRepository.findAll());

    }
}
