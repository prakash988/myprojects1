/**
 * CustomerUserEmployeeCertificatePortletController
 *
 * @author Sreeraj Rajappan
 * @since 08-03-2018
 */
Ext.define('PSAFS.view.dashboard.CustomerUserEmployeeCertificatePortletController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerUserEmployeeCertificatePortletController',

	onButtonClick: function () {
		PSAFS.MainTabPanel.openTab(Ext.apply({},this.getView().getEmployeeCertificateTabConfig()));
	}
});