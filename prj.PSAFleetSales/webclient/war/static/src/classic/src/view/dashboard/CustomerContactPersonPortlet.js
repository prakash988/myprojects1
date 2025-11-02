/**
 * Customer Contact Person Portlet
 *
 * @author adam.dressler
 * @since 03.13.2018
 */
Ext.define('PSAFS.view.dashboard.CustomerContactPersonPortlet', {
	extend: 'BC.component.dashboard.Portlet',
	alias: 'part.psafsCustomerContactPersonPortlet',

	requires: [
		'BC.utils.LinkUtils',
		'Ext.layout.container.VBox',
		'PSAFS.i18n'
	],

	uses: [
		'PSAFS.view.customerUser.person.ContactPersonsTab',
		'PSAFS.view.main.MainTabPanel'
	],

	viewTemplate: {

		title: PSAFS.i18n.text.system.contactperson.title.CONTACTPERSON,

		controller: {  // onRefresh method is required by DashboardTabController
			onRefresh: Ext.emptyFn
		},

		collapsible: false,

		width: 420,
		height: 225,

		portletButtonConfig: {
			iconCls: 'psafs-dashboard-customer-contact-button',
			width: 130,
			height: 130,
			margin: '0 0 0 0',
			padding: '0',
			handler: function () {
				PSAFS.view.main.MainTabPanel.openTab({
					xtype: 'psafsContactPersonsTab'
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
					html: PSAFS.i18n.text.customerportal.dashboard.text.CUSTOMERCONTACTPERSONSTEXT,
					padding: '10 0 0 0'
				},
				{
					flex: 1
				},
				{
					html: '<div style="text-align: right">' + BC.utils.LinkUtils.generateLink(PSAFS.i18n.text.customerportal.dashboard.text.CUSTOMERCONTACTPERSONSLINK,
						function () {
							PSAFS.view.main.MainTabPanel.openTab({
								xtype: 'psafsContactPersonsTab'
							});
						})
					+ '</div>'
				}
			]
		}]
	}
});
