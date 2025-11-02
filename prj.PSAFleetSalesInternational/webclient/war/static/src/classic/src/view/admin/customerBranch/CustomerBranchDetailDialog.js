/**
 * Customer Branch Detail Dialog
 *
 * @author bretislav.kindl
 * @since 10.05.2021
 */
Ext.define('PSAFS.view.admin.customerBranch.CustomerBranchDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerBranchDetailDialog',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextField',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.customerbranch.CustomerBranchDetailOTOModel'
	],

	width: 500,
	closable: false,
	constrain: true,
	modal: true,
	resetOnShow: false,
	modeHolder: true,
	autoForceMode: true,
	validateOnShow: true,
	bind: {
		mode: '{dialogMode}'
	},

	form: {
		xtype: 'bcFormPanel',
		markEditableFields: true,
		trackResetOnLoad: false,
		bindToRecord: 'dialogData',
		buttons: [
			PSAFS.component.Button.createButtonDelete({
				handler: 'onDelete',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					modeBehavior: '{customerBranchDeletionBehaviour}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEdit',
				behavior: BC.utils.BehaviorUtils.behaviors.HIDDEN,
				bind: {
					behavior: '{branchModificationPermission}'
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
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onCloseDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		defaults: {
			xtype: 'bcTextField',
			labelWidth: 110,
			align: 'left',
			margin: '3 0 0 0',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
		},
		items: [
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.admin.CustomerBranch.dialog.label.MARKETNAME,
				metadata: PSAFS.modelGen.admin.customerbranch.CustomerBranchDetailOTOModel.metadata.market,
				forceSelection: true,
				bind: {
					store: '{marketNameStore}',
					permissionLevel: '{marketFieldPermissionLevel}'
				},
				listeners: {
					select: 'onMarketSelect'
				}
			},
			{
				xtype: 'bcBooleanCombo',
				fieldLabel: PSAFS.i18n.text.admin.CustomerBranch.dialog.label.ACTIVE,
				metadata: PSAFS.modelGen.admin.customerbranch.CustomerBranchDetailOTOModel.metadata.active,
				defaultBindProperty: 'value',
				allowBlank: false,
				editable: true,
				iconMapper: PSAFS.IconClassMap,
				iconOnly: true,
				bind: {
					modeBehavior: '{activeBehavior}'
				}
			},
			{
				fieldLabel: PSAFS.i18n.text.admin.CustomerBranch.dialog.label.SECTORID,
				metadata: PSAFS.modelGen.admin.customerbranch.CustomerBranchDetailOTOModel.metadata.customerBranchCode,
			},
			{
				fieldLabel: PSAFS.i18n.text.admin.CustomerBranch.dialog.label.EXTERNALID,
				metadata: PSAFS.modelGen.admin.customerbranch.CustomerBranchDetailOTOModel.metadata.externalCustomerBranchCode,
			},
			{
				fieldLabel: PSAFS.i18n.text.admin.CustomerBranch.dialog.label.NAME,
				metadata: PSAFS.modelGen.admin.customerbranch.CustomerBranchDetailOTOModel.metadata.customerBranchName,
			}
		]
	}
});
