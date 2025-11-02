/**
 * Payment Term Lead Time Detail Dialog
 *
 * @author bretislav.kindl
 * @since 14.04.2023
 */
Ext.define('PSAFS.view.admin.paymentTermLeadTime.dialog.PaymentTermLeadTimeDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsPaymentTermLeadTimeDetailDialog',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.CheckBoxGroup',
		'BC.component.form.NumberField',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'BC.utils.NumberUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeDetailOTOModel',
		'PSAFS.view.admin.paymentTermLeadTime.dialog.PaymentTermLeadTimeDetailDialogController',
		'PSAFS.view.admin.paymentTermLeadTime.dialog.PaymentTermLeadTimeDetailDialogModel'
	],

	viewModel: { type: 'psafsPaymentTermLeadTimeDetailDialogModel' },
	controller: /*  */ 'psafsPaymentTermLeadTimeDetailDialogController',

	width: 600,
	closable: false,
	constrain: true,
	modal: true,
	modeHolder: true,
	validateOnShow: true,
	bind: {
		mode: '{dialogMode}'
	},
	title: PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeDetailDialog.TITLE,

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
					permissionLevel: '{dialogData.paymentTermLeadTimeDeletionPermissionLevel}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEdit',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				hidden: true,
				bind: {
					permissionLevel: '{dialogData.paymentTermLeadTimeModificationPermissionLevel}'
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
				fieldLabel: PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeDetailDialog.paymentTermLeadTimeCode.LABEL,
				metadata: PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeDetailOTOModel.metadata.paymentTermLeadTimeCode,
				permissionLevel: PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeDetailOTOModel.metadata.paymentTermLeadTimeCodeFieldPermissionLevel
			},
			{
				xtype: 'bcNumberField',
				fieldLabel: PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeDetailDialog.leadTimeInDays.LABEL,
				metadata: PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeDetailOTOModel.metadata.leadTimeInDays,
				permissionLevel: PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeDetailOTOModel.metadata.leadTimeInDaysFieldPermissionLevel,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				format: BC.utils.NumberUtils.formats.INTEGER + ' ' + PSAFS.i18n.text.admin.paymentTermLeadTime.dialog.PaymentTermLeadTimeDetailDialog.leadTimeInDays.DAYS
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeDetailDialog.active.LABEL,
				metadata: PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeDetailOTOModel.metadata.active,
				permissionLevel: PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeDetailOTOModel.metadata.isActiveFieldPermissionLevel
			},
			{
				xtype: 'bcCheckBoxGroup',
				fieldLabel: PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeDetailDialog.restrictionListGroup.LABEL,
				metadata: PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeDetailOTOModel.metadata.restrictionList,
				defaultBindProperty: null,
				reference: 'restrictionListGroup',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				columns: 2,
				vertical: true,
				defaults:{
					width: '80%'
				}
			}
		]
	}
});