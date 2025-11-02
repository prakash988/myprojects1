/**
 * CustomerCurrentContractPortlet
 *
 * @author adam.dressler
 * @since 06.12.2017
 */
Ext.define('PSAFS.view.dashboard.CustomerCurrentContractPortlet', {
	extend: 'BC.component.dashboard.Portlet',
	alias: 'part.psafsCustomerCurrentContractPortlet',

	requires: [
		'BC.utils.LinkUtils',
		'Ext.layout.container.VBox',
		'PSAFS.i18n'
	],

	uses: [
		'PSAFS.view.customerUser.contract.CurrentCustomerContractDetailTab',
		'PSAFS.view.main.MainTabPanel'
	],

	viewTemplate: {

		title: PSAFS.i18n.text.customer.contract.title.CURRENT_CUSTOMER_CONTRACT,

		controller: {  // onRefresh method is required by DashboardTabController
			onRefresh: Ext.emptyFn
		},

		collapsible: false,

		width: 420,
		height: 225,

		portletButtonConfig: {
			iconCls: 'psafs-dashboard-customer-contract-button',
			width: 130,
			height: 130,
			margin: '0 0 0 0',
			padding: '0',
			handler: function () {
				PSAFS.view.main.MainTabPanel.openTab({
					xtype: 'psafsCurrentCustomerContractDetailTab'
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
					html: PSAFS.i18n.text.customerportal.dashboard.text.CUSTOMERCURRENTCONTRACTTEXT,
					padding: '10 0 0 0'
				},
				{
					flex: 1
				},
				{
					html: '<div style="text-align: right">' + BC.utils.LinkUtils.generateLink(PSAFS.i18n.text.customerportal.dashboard.text.CUSTOMERCURRENTCONTRACTLINK,
						function () {
							PSAFS.view.main.MainTabPanel.openTab({
								xtype: 'psafsCurrentCustomerContractDetailTab'
							});
						})
					+ '</div>'
				}
			]
		}]
	}
});
