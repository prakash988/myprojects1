/**
 * Payment Term Lead Time Type Detail Dialog
 *
 * @author bretislav.kindl
 * @since 04.04.2023
 */
Ext.define('PSAFS.view.admin.paymentTermLeadTimeType.dialog.PaymentTermLeadTimeTypeDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsPaymentTermLeadTimeTypeDetailDialog',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.CheckBoxGroup',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeTypeDetailOTOModel',
		'PSAFS.view.admin.paymentTermLeadTimeType.dialog.PaymentTermLeadTimeTypeDetailDialogController',
		'PSAFS.view.admin.paymentTermLeadTimeType.dialog.PaymentTermLeadTimeTypeDetailDialogModel'
	],

	viewModel: { type: 'psafsPaymentTermLeadTimeTypeDetailDialogModel' },
	controller: /*  */ 'psafsPaymentTermLeadTimeTypeDetailDialogController',

	width: 600,
	closable: false,
	constrain: true,
	modal: true,
	modeHolder: true,
	validateOnShow: true,
	bind: {
		mode: '{dialogMode}'
	},
	title: PSAFS.i18n.text.admin.paymentTermLeadTimeType.PaymentTermLeadTimeTypeDetailDialog.TITLE,

	listeners: {
		render: 'onRefresh'
	},

	form: {
		xtype: 'bcFormPanel',
		markEditableFields: true,
		trackResetOnLoad: false,
		bindToRecord: 'dialogData',
		buttons: [
			PSAFS.component.Button.createButtonDelete({
				handler: 'onDelete',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				hidden: true,
				bind: {
					permissionLevel: '{dialogData.paymentTermLeadTimeTypeDeletionPermissionLevel}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEdit',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				hidden: true,
				bind: {
					permissionLevel: '{dialogData.paymentTermLeadTimeTypeModificationPermissionLevel}'
				}
			}),
			PSAFS.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancel',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onCloseDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForEditOnly
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		defaults: {
			xtype: 'bcTextField',
			labelWidth: 150,
			align: 'left',
			margin: '3 0 0 0',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
		},
		items: [
			{
				fieldLabel: PSAFS.i18n.text.admin.paymentTermLeadTimeType.PaymentTermLeadTimeTypeDetailDialog.paymentTermLeadTimeTypeCode.LABEL,
				metadata: PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeTypeDetailOTOModel.metadata.paymentTermLeadTimeTypeCode,
				permissionLevel: PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeTypeDetailOTOModel.metadata.paymentTermLeadTimeTypeCodeFieldPermissionLevel
			},
			{
				xtype: 'container',
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				items: [
					{
						xtype: 'bcTextField',
						fieldLabel: PSAFS.i18n.text.admin.paymentTermLeadTimeType.PaymentTermLeadTimeTypeDetailDialog.paymentTermLeadTimeTypeName.LABEL,
						metadata: PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeTypeDetailOTOModel.metadata.paymentTermLeadTimeTypeName,
						permissionLevel: PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeTypeDetailOTOModel.metadata.paymentTermLeadTimeTypeNameFieldPermissionLevel,
						flex: 1,
						labelWidth: 150,
						align: 'left',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
					},
					PSAFS.component.Button.createButton({
						iconCls: 'fa fa-globe',
						tooltip: PSAFS.i18n.text.admin.paymentTermLeadTimeType.PaymentTermLeadTimeTypeDetailDialog.btn.localization.TOOLTIP,
						// formLine: true,
						handler: 'onLocalizationBtnClick',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
						bind: {
							permissionLevel: '{dialogData.localizationViewingPermissionLevel}'
						}
					})

				]
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.admin.paymentTermLeadTimeType.PaymentTermLeadTimeTypeDetailDialog.active.LABEL,
				metadata: PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeTypeDetailOTOModel.metadata.active,
				permissionLevel: PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeTypeDetailOTOModel.metadata.isActiveFieldPermissionLevel
			},
			{
				xtype: 'bcCheckBoxGroup',
				fieldLabel: PSAFS.i18n.text.admin.paymentTermLeadTimeType.PaymentTermLeadTimeTypeDetailDialog.restrictionListGroup.LABEL,
				metadata: PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeTypeDetailOTOModel.metadata.restrictionList,
				defaultBindProperty: null,
				reference: 'restrictionListGroup',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				columns: 2,
				vertical: true,
				defaults: {
					width: '80%'
				}
			}
		]
	}
});