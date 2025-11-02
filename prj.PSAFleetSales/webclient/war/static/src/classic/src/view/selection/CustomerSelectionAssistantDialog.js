/**
 * CustomerSelectionAssistantDialog
 *
 * @author Sreeraj Rajappan
 * @since 27-02-2018
 */
Ext.define('PSAFS.view.selection.CustomerSelectionAssistantDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerSelectionAssistantDialog',

	singleton: true,

	requires: [
		'BC.component.form.BooleanCombo', //required here
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'Ext.container.Container',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.EnumMetadata',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerSelectionItemOTOModel',
		'PSAFS.view.selection.CustomerSelectionAssistantDialogController',
		'PSAFS.view.selection.CustomerSelectionAssistantDialogViewModel'
	],

	viewModel: { type: 'psafsCustomerSelectionAssistantDialogViewModel' },
	controller: 'psafsCustomerSelectionAssistantDialogController',

	width: 420,
	height: 525,
	resetOnShow: true,
	validateOnShow: true,

	defaultContext: 'mandant',

	title: PSAFS.i18n.text.customer.interest.dlg.title.MODIFYINTERESTS,
	tools : [{
		type : 'help',
		tooltip : PSAFS.i18n.text.customer.interest.text.INTERESTMODIFICATIONHELP,
		handler : Ext.emptyFn,
		style : 'cursor: default;'
	}],

	modeHolder: true,
	autoForceMode: true,

	form: {
		xtype: 'bcFormPanel',
		margin: 0,
		padding: 0,
		markEditableFields: true,
		trackResetOnLoad: true,
		bbar: [
			'->',
			PSAFS.component.Button.createButtonSave({
				handler: 'onDlgSave',
				formBind: true
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancel'
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		scrollable: true,
		defaults: {
			labelWidth: 140,
			defaults: {
				labelWidth: 140
			}
		},

		items: [
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.customer.selection.field.label.SELECTIONNAME,
				editable: true,
				hideTrigger: true,
				allowBlank: false,
				minChars: 1,
				queryParam: 'query',
				metadata: PSAFS.modelGen.customer.CustomerSelectionItemOTOModel.metadata.customerSelectionId,
				labelStyle: 'padding-top: 2px !important;',
				margin: '0 0 3 0',
				bind: {
					store: '{customerSelectionStore}',
					selection: '{selectedCustomer}'
				},
				forceSelection: true
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: PSAFS.i18n.text.customer.interest.field.label.CUSTOMERINTERESTTYPE,
				enumName: PSAFS.EnumMetadata.customer.CustomerInterestType.systemName,
				allowBlank: false,
				bind: {
					selection: '{selectedInterestType}'
				},
				listeners: {
					select: 'onInterestTypeSelect'
				}
			},
			{
				xtype: 'container',
				margin: '20 0',
				padding: 0,
				style: 'border: solid 1px #e7e7e7'
			},
			{
				xtype: 'bcFormPanel',
				markEditableFields: true,
				items: [
					{
						xtype: 'container',
						layout: {
							type: 'vbox'
						},
						reference: 'interestItemsHolder'
					}
				]
			}
		]
	}
});