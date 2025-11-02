/**
 * Customer Portlet
 *
 * @author adam.dressler
 * @since 17.10.2017
 */
Ext.define('PSAFS.view.dashboard.CustomerPortlet', {
	extend: 'BC.component.dashboard.Portlet',
	alias: 'part.psafsCustomerPortlet',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'Ext.form.FieldContainer',
		'Ext.form.field.Checkbox',
		'Ext.layout.container.VBox',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerOverviewOTOModel',
		'PSAFS.view.dashboard.CustomerPortletController',
		'PSAFS.view.dashboard.CustomerPortletViewModel'
	],

	uses: [
		'PSAFS.view.customer.CustomerBrowseTab'
	],

	viewTemplate: {
		title: PSAFS.i18n.text.customer.dashboard.title.MYCUSTOMERS,

		controller: /*  */ 'psafsCustomerPortletController',
		viewModel: { type: 'psafsCustomerPortletViewModel' },

		getCustomerDetailsTabConfig: function () {
			return {
				xtype: 'psafsCustomerBrowseTab'
			};
		},

		listeners: {
			render: 'onRender',
			refresh: 'onRefresh'
		},

		collapsible: false,

		width: 420,
		height: 225,

		portletButtonConfig: {
			iconCls: 'psafs-dashboard-portlet-button',
			width: 130,
			height: 130,
			margin: '0 0 0 0',
			padding: '0',
			handler: 'onButtonClick'
		},

		items: [
			{
				xtype: 'bcFormPanel',
				defaults: {
					xtype: 'bcDisplayField',
					cls: 'right-aligned-displayField margin-top-2'
				},
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				width: 286,
				items: (function () {

					var customerOverviewOTO = PSAFS.modelGen.customer.CustomerOverviewOTOModel.metadata;

					return [
						{
							xtype: 'checkboxfield',
							reference: 'directCheckBox',
							fieldLabel: PSAFS.i18n.text.customer.dashboard.field.label.ONLYDIRCECTCUSTOMERCARE,
							labelWidth: 110,
							hidden: true,
							highlight: false,
							bind: {
								value: '{onlyDirectCustomerCare}',
								hidden: '{customerPortletData.dealerUserContext}'
							},
							height: 12,
							listeners: {
								change: 'onDirectCareChange'
							}
						},
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: PSAFS.i18n.text.customer.dashboard.field.label.FORSALESAREARESPONSIBLEUSER,
							labelWidth: 110,
							editable: true,
							hideTrigger: true,
							defaultBindProperty: 'selection',
							hidden: true,
							minChars: 3,
							queryParam: 'query',
							bind: {
								store: '{overviewUsersStore}',
								selection: '{customerPortletData.' + customerOverviewOTO.salesAreaResponsibleUser.name + '}',
								hidden: '{!salesAreaResponsibleUserHidden}'
							},
							listeners: {
								select: 'onSalesAreaResponsibleUserSelect'
							},
							width: 270
						},
						{
							xtype: 'fieldcontainer',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							flex: 1,
							defaults: {
								xtype: 'bcDisplayField',
								labelWidth: 150,
								height: 8,
								cls: 'margin-top-2'
							}
						},
						{
							hidden: true,
							bind: {
								value: '{customerPortletData.' + customerOverviewOTO.customers.name + '}',
								fieldLabel: '{customersCountFieldLabel}',
								behavior: '{customersBehavior}'
							},
							height: 8,
							labelWidth: 120,
							renderer: 'displayRenderer'
						},
						{
							bind: {
								value: '{customerPortletData.' + customerOverviewOTO.prospectiveCustomers.name + '}',
								fieldLabel: '{prospectiveCustomersCountFieldLabel}',
								behavior: '{prospectiveCustomersBehavior}'
							},
							height: 8,
							labelWidth: 120,
							renderer: 'displayRenderer'
						},
						{
							bind: {
								value: '{customerPortletData.' + customerOverviewOTO.formerCustomers.name + '}',
								fieldLabel: '{formerCustomersCountFieldLabel}',
								behavior: '{formerCustomersBehavior}'
							},
							labelWidth: 120,
							height: 8,
							renderer: 'displayRenderer'
						}
					]
				})()
			}
		]
	}
});