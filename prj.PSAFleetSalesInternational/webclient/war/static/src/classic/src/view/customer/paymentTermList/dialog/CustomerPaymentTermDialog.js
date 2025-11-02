/**
 * Customer Payment Term Dialog
 *
 * @author bretislav.kindl
 * @since 30.03.2023
 */
Ext.define('PSAFS.view.customer.paymentTermList.dialog.CustomerPaymentTermDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerPaymentTermDialog',

	requires: [
		'BC.component.form.DateField',
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermDetailOTOModel',
		'PSAFS.view.customer.paymentTermList.dialog.CustomerPaymentTermDialogController',
		'PSAFS.view.customer.paymentTermList.dialog.CustomerPaymentTermDialogViewModel'
	],

	controller: /*  */ 'psafsCustomerPaymentTermDialogController',
	viewModel: { type: 'psafsCustomerPaymentTermDialogViewModel' },

	title: PSAFS.i18n.text.customer.paymentTermList.CustomerPaymentTermDialog.TITLE,

	modal: true,
	modeHolder: true,

	listeners: {
		render: 'onRefresh'
	},

	bind: {
		mode: '{dialogMode}',
		title: '{dialogTitle}'
	},
	width: 600,

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'dialogData',
		markEditableFields: true,
		trackResetOnLoad: false,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		fieldDefaults: {
			labelWidth: 180,
		},
		bbar: [
			'->',
			PSAFS.component.Button.createButtonSave({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				handler: 'onSave',
				hidden: true,
				formBind: true
			}),
			PSAFS.component.Button.createButtonEdit({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				handler: 'onEdit',
				formBind: true,
				hidden: true,
				bind: {
					permissionLevel: '{dialogData.customerPaymentTermModificationPermissionLevel}'
				}
			}),
			PSAFS.component.Button.createButtonCancel({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly,
				hidden: true,
				handler: 'onCancel'
			}),
			PSAFS.component.Button.createButtonClose({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForEditOnly,
				hidden: true,
				handler: 'onClose'
			})
		],

		dockedItems: [
			{
				xtype: 'container',
				dock: 'top',
				margin: '0 10',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				items: [
					{
						xtype: 'bcDisplayField',
						fieldLabel: PSAFS.i18n.text.customer.paymentTermList.CustomerPaymentTermDialog.form.customerLegalName.LABEL,
						metadata: PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermDetailOTOModel.metadata.customerLegalName,
						fieldStyle: 'font-weight: bold;'
					},
					{
						xtype: 'container',
						layout: {
							type: 'hbox',
							align: 'stretch'
						},
						items: [
							{
								xtype: 'bcDisplayField',
								fieldLabel: PSAFS.i18n.text.customer.paymentTermList.CustomerPaymentTermDialog.form.customerVatIdent.LABEL,
								metadata: PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermDetailOTOModel.metadata.customerVatIdent,
								flex: 2
							},
							{
								xtype: 'bcDisplayField',
								fieldLabel: PSAFS.i18n.text.customer.paymentTermList.CustomerPaymentTermDialog.form.customerNationalIdent.LABEL,
								metadata: PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermDetailOTOModel.metadata.customerNationalIdent,
								labelWidth: 80,
								flex: 1
							},
						]
					}

				]
			},
		],

		items: [
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.customer.paymentTermList.CustomerPaymentTermDialog.form.paymentTermLeadTimeType.LABEL,
				metadata: PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermDetailOTOModel.metadata.paymentTermLeadTimeType,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					store: '{paymentTermLeadTimeTypeStore}',
				}
			},
			{
				xtype: 'fieldcontainer',
				fieldLabel: PSAFS.i18n.text.customer.paymentTermList.CustomerPaymentTermDialog.form.paymentTermLeadTime.LABEL,
				layout: 'hbox',
				items: [
					{
						xtype: 'bcKeyValueCombo',
						metadata: PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermDetailOTOModel.metadata.paymentTermLeadTime,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						forceSelection: true,
						editable: false,
						width: 120,
						bind: {
							store: '{paymentTermLeadTimeStore}',
						}
					},
					{
						xtype: 'component',
						html: 'days',
						margin: '4 8'
					}
				]
			},

			{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.customer.paymentTermList.CustomerPaymentTermDialog.form.validSince.LABEL,
				metadata: PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermDetailOTOModel.metadata.validSince,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				maxWidth: 300,
				bind: {
					maxValue: '{dialogData.maximalValidSince}',
					minValue: '{dialogData.minimalValidSince}'
				}
			},
			{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.customer.paymentTermList.CustomerPaymentTermDialog.form.validUntil.LABEL,
				metadata: PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermDetailOTOModel.metadata.validUntil,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				maxWidth: 300,
				bind: {
					minValue: '{dialogData.validSince}'
				}
			},

		]
	}
});