/**
 * CustomerUserEmployeeCertificatePortlet
 *
 * @author Sreeraj Rajappan
 * @since 08-03-2018
 */
Ext.define('PSAFS.view.dashboard.CustomerUserEmployeeCertificatePortlet', {
	extend: 'BC.component.dashboard.Portlet',
	alias: 'part.psafsCustomerUserEmployeeCertificatePortlet',

	requires: [
		'BC.utils.LinkUtils',
		'Ext.layout.container.VBox',
		'PSAFS.i18n'
	],

	uses: [
		'PSAFS.view.customerUser.certificate.CustomerContractEmployeeCertificateBrowseTab',
		'PSAFS.view.main.MainTabPanel'
	],

	viewTemplate: {

		title: PSAFS.i18n.text.customer.contract.employeecertificate.title.EMPLOYEE_CERTIFICATE,

		controller: {  // onRefresh method is required by DashboardTabController
			onRefresh: Ext.emptyFn
		},

		collapsible: false,

		width: 420,
		height: 225,

		portletButtonConfig: {
			iconCls: 'psafs-certificate-dashboard-portlet-button',
			width: 130,
			height: 130,
			margin: '0 0 0 0',
			padding: '0',
			handler: function () {
				PSAFS.view.main.MainTabPanel.openTab({
					xtype: 'psafsCustomerContractEmployeeCertificateBrowseTab'
				});
			}
		},

		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		listeners: {
			refresh: Ext.emptyFn
		},

		items: [{
			xtype: 'container',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			width: 270,
			height: 170,
			items: [
				{
					html: PSAFS.i18n.text.customerportal.dashboard.text.CUSTOMERCERTIFICATETEXT,
					padding: '10 0 0 0'
				},
				{
					flex: 1
				},
				{
					html: '<div style="text-align: right">' + BC.utils.LinkUtils.generateLink(PSAFS.i18n.text.customerportal.dashboard.text.CUSTOMERCERTIFICATELINK,
						function () {
							PSAFS.view.main.MainTabPanel.openTab({
								xtype: 'psafsCustomerContractEmployeeCertificateBrowseTab'
							});
						})
					+ '</div>'
				}
			]
		}
		]
	}
});