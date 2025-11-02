/**
 * Customer Category Structure Member Dialog
 *
 * @author bretislav.kindl
 * @since 18.08.2023
 */
Ext.define('SDBP.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.sdbpCustomerCategoryStructureMemberDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.CheckBox',
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'SDBP.i18n',
		'SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel',
		'SDBP.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialogController',
		'SDBP.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialogViewModel'
	],

	viewModel: { type: 'sdbpCustomerCategoryStructureMemberDialogViewModel' },
	controller: /*  */ 'sdbpCustomerCategoryStructureMemberDialogController',

	modeHolder: true,
	bind: {
		mode: '{dialogMode}',
		title: '{dialogTitle}'
	},

	listeners: {
		render: 'onRefresh'
	},

	/**
	 * @event memberModificationResult
	 * @param memberModificationResult
	 */

	margin: 0,
	padding: 0,

	width: 800,
	closable: false,
	constrain: true,
	modal: true,

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'detailData',
		markEditableFields: true,
		trackResetOnLoad: false,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		defaults: {
			labelWidth: 240
		},
		buttons: [
			BC.component.Button.createButtonDelete({
				handler: 'onDelete',
				margin: '0 0 0 5',
				bind: {
					modeBehavior: '{mbBtnDelete}'
				}
			}),
			'->',
			BC.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly

			}),
			BC.component.Button.createButtonCancel({
				handler: 'onEditCancel',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
			}),
			BC.component.Button.createButtonEdit({
				handler: 'onEdit',
				modeBehavior: null,
				bind: {
					modeBehavior: '{mbBtnEdit}',
				}
			}),
			BC.component.Button.createButtonClose({
				handler: 'onCloseDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForEditOnly
			})
		],
		items: [
			{
				xtype: 'bcTextField',
				metadata: SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.customerCategoryName,
				permissionLevel: SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.customerCategoryNameFieldPermissionLevel,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					fieldLabel: '{customerCategoryNameFieldLabel}'
				}
			},
			{
				xtype: 'bcTextField',
				metadata: SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.customerCategoryCode,
				permissionLevel: SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.customerCategoryCodeFieldPermissionLevel,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					fieldLabel: '{customerCategoryCodeFieldLabel}'
				}
			},
			{
				xtype: 'bcCheckBox',
				metadata: SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.active,
				permissionLevel: SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.activityFieldPermissionLevel,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					fieldLabel: '{activeFieldLabel}'
				}
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: SDBP.i18n.text.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialog.field.ACTIVE,
				metadata: SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.demoCarCustomerCategory,
				permissionLevel: SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.isDemoCarCustomerCategoryFieldPermissionLevel,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				metadata: SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.parentCustomerCategory,
				permissionLevel: SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.parentCustomerCategoryFieldPermissionLevel,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					fieldLabel: '{parentCustomerCategoryFieldLabel}',
					store: '{parentCustomerCategoryStore}'
				},
				forceSelection: true,
				editable: false
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: SDBP.i18n.text.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialog.field.INCENTIVETYPE,
				metadata: SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.incentiveType,
				permissionLevel: SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.incentiveTypeFieldPermissionLevel,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				forceSelection: true,
				editable: false,
				margin: '24 0 0 0'
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: SDBP.i18n.text.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialog.field.CUSTOMERCLUSTER,
				metadata: SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.customerCluster,
				permissionLevel: SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.customerClusterFieldPermissionLevel,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					store: '{customerClusterStore}'
				},
				forceSelection: true,
				editable: false
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: SDBP.i18n.text.VIEW_ADMIN_CUSTOMERCATEGORY_DETAIL_DIALOG_CUSTOMERCATEGORYSTRUCTUREMEMBERDIALOG_FIELD_CUSTOMERCATEGORYKPI_SUMMIERUNG___DWH_RELEVANT,
				metadata: SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.customerCategoryKpi,
				permissionLevel: SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.customerCategoryKpiFieldPermissionLevel,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					store: '{customerCategoryKpiStore}'
				},
				forceSelection: true,
				editable: false
			},


			{
				xtype: 'bcDisplayField',
				fieldLabel: SDBP.i18n.text.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialog.label.CREATEDAT,
				metadata: SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.createdAt,
				margin: '24 0 0 0'
			},
			{
				xtype: 'bcDisplayField',
				fieldLabel: SDBP.i18n.text.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialog.label.CREATEDBYUSERNAME,
				metadata: SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.createdByUserName,
			},
			{
				xtype: 'bcDisplayField',
				fieldLabel: SDBP.i18n.text.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialog.label.CHANGEDAT,
				metadata: SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.changedAt,
			},
			{
				xtype: 'bcDisplayField',
				fieldLabel: SDBP.i18n.text.view.admin.customerCategory.detail.dialog.CustomerCategoryStructureMemberDialog.label.CHANGEDBYUSERNAME,
				metadata: SDBP.modelGen.admin.customer.CustomerCategoryStructureMemberDetailOTOModel.metadata.changedByUserName,
			}
		]
	},
});