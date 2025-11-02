/**
 * Contact portlet
 *
 * @author adam.dressler
 * @since 01.12.2017
 */
Ext.define('PSAFS.view.dashboard.ContactPortlet', {
	extend: 'BC.component.dashboard.Portlet',
	alias: 'part.psafsContactPortlet',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'Ext.layout.container.VBox',
		'PSAFS.i18n',
		'PSAFS.modelGen.dashboard.contact.ContactPortletDataOTOModel',
		'PSAFS.view.contact.ContactBrowseTab',
		'PSAFS.view.dashboard.ContactPortletController',
		'PSAFS.view.dashboard.ContactPortletViewModel'
	],

	listeners: { 'render': 'onRender', 'refresh': 'onRefresh' },

	viewTemplate: {
		controller: 'psafsContactPortletController',
		viewModel: {
			type: 'psafsContactPortletViewModel'
		},

		getCustomerDetailsTabConfig: function () {
			return {
				xtype: 'psafsContactBrowseTab'
			};
		},

		collapsible: false,

		title: PSAFS.i18n.text.contact.dashboard.title.MYCONTACT,

		width: 420,
		height: 225,

		portletButtonConfig: {
			iconCls: 'psafs-dashboard-contact-button',
			width: 130,
			height: 130,
			margin: '0 0 0 0',
			padding: '0',
			handler: 'onButtonClick'
		},

		flex: 1,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		items: [
			{
				xtype: 'bcFormPanel',
				bindToRecord: 'customerContactPortletData',
				flex: 1,
				defaults: {
					flex: 1,
					width: 270,
					xtype: 'bcDisplayField',
					cls: 'right-aligned-displayField',
					labelWidth: 200,
					renderer: 'contactRenderer',
					style: {
						'padding-left': '20px'
					}
				},
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				items: (function () {
					var contactOTO = PSAFS.modelGen.dashboard.contact.ContactPortletDataOTOModel.metadata;

					return [
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: PSAFS.i18n.text.contact.field.label.CONTACTFOR,
							isFormField: false,
							emptyText: BC.User.displayName,
							labelWidth: 90,
							editable: true,
							hideTrigger: true,
							defaultBindProperty: 'selection',
							name: 'contactCombo',
							hidden: true,
							minChars: 3,
							style: {},
							bind: {
								store: '{contactComboStore}',
								selection: '{userId}',
								hidden: '{!contactComboHidden}'
							},
							listeners: {
								select: 'onContactComboStoreSelection'
							}
						},
						{
							fieldLabel: PSAFS.i18n.text.contact.dashboard.ALLCONTACTS,
							metadata: contactOTO.allContacts,
							renderer: 'contactRenderer',
							style: {}
						},
						{
							xtype: 'container',
							html: PSAFS.i18n.text.common.field.label.THEREOF,
							style: {}
						},
						{
							cls: 'icon-red-light right-aligned-displayField',
							fieldLabel: PSAFS.i18n.text.dashboard.contact.field.label.REDTASK,
							metadata: contactOTO.redContacts,
							height: 8,
							renderer: 'contactRenderer'
						},
						{
							cls: 'icon-yellow-light right-aligned-displayField',
							fieldLabel: PSAFS.i18n.text.dashboard.contact.field.label.YELLOWTASK,
							metadata: contactOTO.yellowContacts,
							height: 8,
							renderer: 'contactRenderer'
						},
						{
							cls: 'icon-green-light right-aligned-displayField',
							fieldLabel: PSAFS.i18n.text.dashboard.contact.field.label.GREENTASK,
							metadata: contactOTO.greenContacts,
							height: 8,
							renderer: 'contactRenderer'
						}
					]
				})()
			}
		]
	}
});