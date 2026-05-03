package org.rajat.ControllerLayer;

import org.rajat.ServiceLayer.MassagePublisherService;

public class MassagePublisherController {

    private MassagePublisherService massagePublisherService;

    public MassagePublisherController(MassagePublisherService massagePublisherService){
        this.massagePublisherService = massagePublisherService;
    }

    public  void publishMessage(String topicId, String content){



    }


}
