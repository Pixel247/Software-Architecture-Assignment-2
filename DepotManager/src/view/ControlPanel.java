/*
 *  complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package view;

import controller.DepotController;
import java.io.IOException;
import model.ProcessingResult;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


/** Holds the buttons the user interacts with to drive the simulation. */
public class ControlPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final JButton processNextButton = new JButton("Process Next Customer");
    private final JButton endDayButton = new JButton("End Day");

    /**
     * Creates the panel of buttons that drive the simulation. It must
     * contain at least a "Process Next Customer" button, which asks the
     * controller to process the next customer and shows the result in the
     * processing panel, and an "End Day" button, which asks the controller to
     * write the end-of-day report and log file and tells the user (with a
     * dialog) whether this succeeded. Use anonymous ActionListener classes,
     * not lambdas.
     *
     * @param controller      the controller that performs the actions
     * @param processingPanel the panel in which to show each processing result
     */
    public ControlPanel(DepotController controller, ProcessingPanel processingPanel) {
    	setLayout (new FlowLayout());
    	add(endDayButton);
    	add(processNextButton);
    	
    	processNextButton.addActionListener(new ActionListener() { 
    		public void actionPerformed (ActionEvent action) {
    			ProcessingResult result = controller.processNextCustomer();
    			processingPanel.showResult(result);
    		}
    	});
    	
    	endDayButton.addActionListener(new ActionListener() {
    		public void actionPerformed (ActionEvent action) {
    			try { 
    				controller.endDay("report.txt","log.txt");
    				JOptionPane.showMessageDialog(null, "End of Day was completed successfully");
    			}
    			catch (IOException ex){
    				JOptionPane.showMessageDialog(null, "End of Day was not successfully completed");
    			}
    			
    		}
    	});
    	
            }
}
