package com.example;

import net.runelite.api.Client;
import net.runelite.api.Perspective;
import net.runelite.api.Point;
import net.runelite.api.coords.LocalPoint;
import net.runelite.api.coords.WorldPoint;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.OverlayUtil;

import javax.inject.Inject;
import java.awt.*;
import java.util.Map;
import java.util.Set;

//@Inject
///*private ExampleConfig config;*/

//public class TrailOverlay<entry> extends Overlay
//{
//    int entry = 0;
//
//    private final Client client;
////    private final Set<WorldPoint> walkedTiles;
//    private final Map<WorldPoint, entry> walkedTiles;
//
//    public TrailOverlay(Client client, Map<WorldPoint, entry> walkedTiles)
//    {
//        this.client = client;
//        this.walkedTiles = walkedTiles;
//
//        setPosition(OverlayPosition.DYNAMIC);
//        setLayer(OverlayLayer.ABOVE_SCENE);
//    }
//
//    @Override
//    public Dimension render(Graphics2D graphics)
//    {
////        for (WorldPoint point : walkedTiles)
////        {
////            LocalPoint local = LocalPoint.fromWorld(client, point);
////
////            if (local == null)
////            {
////                continue;
////            }
////
////            Polygon polygon = Perspective.getCanvasTilePoly(client, local);
////
////            if (polygon == null)
////            {
////                continue;
////            }
////
////            graphics.setColor(new Color(0, 255, 0, 50));
////            graphics.fillPolygon(polygon);
////
////            graphics.setColor(Color.GREEN);
////            graphics.drawPolygon(polygon);
////        }
////
////        return null;
////
//        for (Map.Entry<WorldPoint, Integer> entry : walkedTiles.entrySet())
//        {
//            WorldPoint point = entry.getKey();
//            int number = entry.getValue();
//
//            LocalPoint local = LocalPoint.fromWorld(client, point);
//            if (local == null) continue;
//
//            Polygon polygon = Perspective.getCanvasTilePoly(client, local);
//            if (polygon == null) continue;
//
//            graphics.setColor(new Color(0, 255, 0, 50));
//            graphics.fillPolygon(polygon);
//
//            graphics.setColor(Color.GREEN);
//            graphics.drawPolygon(polygon);
//
//            Point textPoint = Perspective.getCanvasTextLocation(
//                    client, graphics, local, String.valueOf(number), 0
//            );
//
//            if (textPoint != null)
//            {
//                OverlayUtil.renderTextLocation(
//                        graphics, textPoint, String.valueOf(number), Color.WHITE
//                );
//            }
//        }
//return null;}}
//


public class TrailOverlay extends Overlay
{

//    @Inject
//    private ExampleConfig config;

    private final ExampleConfig config = null;

    private final Client client;
    private final Map<WorldPoint, Integer> walkedTiles;

    public TrailOverlay(Client client, Map<WorldPoint, Integer> walkedTiles, ExampleConfig config)
    {
        this.client = client;
        this.walkedTiles = walkedTiles;

        setPosition(OverlayPosition.DYNAMIC);
        setLayer(OverlayLayer.ABOVE_SCENE);
//        this.config = null;
    }

    @Override
    public Dimension render(Graphics2D graphics)
    {
        System.out.println("CONFIG: " + config);
        System.out.println("SETTING: " + (config == null ? "CONFIG IS NULL" : config.doExistTiles()));
        //stinbkuy
        if(config.doExistTiles()){return null;}

        for (Map.Entry<WorldPoint, Integer> entry : walkedTiles.entrySet())
        {
            WorldPoint point = entry.getKey();
            int number = entry.getValue();

            LocalPoint local = LocalPoint.fromWorld(client, point);
            if (local == null) continue;

            Polygon polygon = Perspective.getCanvasTilePoly(client, local);
            if (polygon == null) continue;

            graphics.setColor(new Color(0, 255, 0, 50));
            graphics.fillPolygon(polygon);

            graphics.setColor(Color.GREEN);
            graphics.drawPolygon(polygon);

            Point textPoint = Perspective.getCanvasTextLocation(
                    client, graphics, local, String.valueOf(number), 0
            );

            if (textPoint != null)
            {
                graphics.setFont(new Font("Arial", Font.BOLD, 64));
                OverlayUtil.renderTextLocation(
                        graphics, textPoint, String.valueOf(number), Color.WHITE
                );
            }
        }

        return null;
    }
}
