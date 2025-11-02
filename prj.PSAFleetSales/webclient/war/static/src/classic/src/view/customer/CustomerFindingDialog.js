/**
 * CustomerFindingDialog
 *
 * @author Sreeraj Rajappan
 * @since 23-01-2018
 */
Ext.define('PSAFS.view.customer.CustomerFindingDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerFindingDialog',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	width: 500,

	closable: false,
	constrain: true,
	modal: true,
	modeHolder: true,
	autoForceMode: true,

	listeners: {
		show: 'onDlgRender'
	},

	form: {
		xtype: 'bcFormPanel',
		margin: 0,
		padding: 0,
		markEditableFields: true,
		trackResetOnLoad: true,
		bbar: [
			'->',
			PSAFS.component.Button.createButtonSave({
				handler: 'onCustomerFindingDialogSave',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
				disabled: true,
				formBind: true
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onCustomerFindingDialogClose',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			})
		],

		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		defaults: {
			margin: '5 0 0 0',
			labelWidth: 85
		},
		items: [
			{
				xtype: 'bcKeyValueCombo',
				editable: true,
				hideTrigger: true,
				width: 450,
				minChars: 3,
				allowBlank: false,
				labelStyle: 'padding-top: 2px !important;',
				queryParam: 'query',
				bind: {
					store: '{customerStore}',
					selection: '{selectedCustomerByMandant}',
					fieldLabel: '{mandant1Label}',
					emptyText: '{mandant1EmptyText}'
				}
			},
			{
				xtype: 'bcKeyValueCombo',
				editable: true,
				hideTrigger: true,
				width: 450,
				minChars: 3,
				allowBlank: false,
				labelStyle: 'padding-top: 2px !important;',
				queryParam: 'query',
				bind: {
					store: '{customerStore2}',
					selection: '{selectedCustomerByMandant2}',
					fieldLabel: '{mandant2Label}',
					emptyText: '{mandant2EmptyText}'
				}
			}
		]
	}
});