/**
 * Benefit Detail Dialog
 *
 * @author Vivek.gn
 * @since 27-05-2021
 */
Ext.define('PSAFS.view.admin.benefit.BenefitDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsBenefitDetailDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.benefit.BenefitDetailOTOModel'
	],

	width: 600,
	modal: true,
	title: PSAFS.i18n.text.admin.benefitDetailDialog.TITLE,
	validateOnShow: true,
	scrollable: true,

	modeHolder: true,
	bind: {
		mode: '{benefitDetailDialogMode}'
	},

	form: {
		margin: 0,
		padding: 0,
		markEditableFields: true,
		trackResetOnLoad: true,
		bindToRecord: 'benefitDetailData',
		buttons: [
			BC.component.Button.createButtonDelete({
				handler: 'onDelete',
				hidden: true,
				bind: {
					permissionLevel: '{benefitDeletionPermissionLevel}'
				}
			}),
			'->',
			BC.component.Button.createButtonEdit({
				handler: 'onEdit',
				hidden: true,
				bind: {
					permissionLevel: '{benefitModificationPermissionLevel}'
				}
			}),
			BC.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			BC.component.Button.createButtonCancel({
				handler: 'onCancel',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
			}),
			BC.component.Button.createButtonClose({
				handler: 'onCloseDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForEditOnly
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		fieldDefaults: {
			labelWidth: 160
		},
		items: [
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.MARKET,
				metadata: PSAFS.modelGen.admin.benefit.BenefitDetailOTOModel.metadata.market,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					store: '{benefitMarketStore}',
					permissionLevel: '{marketFieldPermissionLevel}'
				},
				listeners: {
					change: 'onMarketChange'
				}
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.admin.benefitDetailDialog.BENEFITCODE,
				metadata: PSAFS.modelGen.admin.benefit.BenefitDetailOTOModel.metadata.benefitCode,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.admin.benefitDetailDialog.BENEFITNAME,
				metadata: PSAFS.modelGen.admin.benefit.BenefitDetailOTOModel.metadata.benefitName,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			{
				xtype: 'bcTextArea',
				fieldLabel: PSAFS.i18n.text.admin.benefitDetailDialog.DEFAULTDESCRIPTION,
				metadata: PSAFS.modelGen.admin.benefit.BenefitDetailOTOModel.metadata.defaultDescription,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				labelStyle: 'vertical-align: top; padding-top: 5px',
				height: 100
			}
		]
	}
});