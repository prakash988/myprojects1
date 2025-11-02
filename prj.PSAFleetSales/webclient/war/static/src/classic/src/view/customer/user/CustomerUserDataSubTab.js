/**
 * CustomerUserDataSubTab
 *
 * @author petr.darbujan
 * @since 18.10.2018
 */
Ext.define('PSAFS.view.customer.user.CustomerUserDataSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsCustomerUserDataSubTab',

	requires: [
		'BC.component.form.FormPanel',
		'BC.component.form.NumberField',
		'BC.utils.BehaviorUtils',
		'Ext.form.FieldSet',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.component.form.FormDisplayField',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerUserDataOTOModel',
		'PSAFS.view.customer.user.CustomerUserDataSubTabController',
		'PSAFS.view.customer.user.CustomerUserDataSubTabViewModel'
	],


	viewModel: { type: 'psafsCustomerUserDataSubTabViewModel' },
	controller: /*  */ 'psafsCustomerUserDataSubTabController',

	title: PSAFS.i18n.text.customer.user.title.CUSTOMERDATA,

	layout: {
		type: 'fit'
	},

	listeners: {
		render: 'onRefresh'
	},

	modeHolder: true,
	bind: {
		mode: '{slaveTabMode}'
	},

	tbar: [
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit'
		}),
		PSAFS.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onEditCancel'
		})
	],

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'customerUserData',
			markEditableFields: true,
			layout: 'vbox',
			minHeight: 80,
			scrollable: true,
			fieldDefaults: {
				labelWidth: 200
			},
			items: [
				{
					xtype: 'fieldset',
					title: PSAFS.i18n.text.customer.user.title.CUSTOMERUSERCOUNT,
					width: 350,
					items: [
						{
							xtype: 'psafsFormDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.user.field.label.CURRENTCUSTOMERUSERCOUNT,
							metadata: PSAFS.modelGen.customer.CustomerUserDataOTOModel.metadata.currentCustomerUserCount
						},
						{
							xtype: 'bcNumberField',
							width: 320,
							fieldLabel: PSAFS.i18n.text.customer.user.field.label.MAXCUSTOMERUSERCOUNT,
							metadata: PSAFS.modelGen.customer.CustomerUserDataOTOModel.metadata.maximalCustomerUserCount,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
						}
					]
				}
			]
		}
	]
});