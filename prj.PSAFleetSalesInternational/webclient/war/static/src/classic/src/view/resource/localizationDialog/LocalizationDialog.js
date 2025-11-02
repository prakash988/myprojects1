/**
 * Localization Detail Dialog
 *
 * @author bretislav.kindl
 * @since 05.06.2023
 */
Ext.define('PSAFS.view.resource.localizationDialog.LocalizationDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsLocalizationDialog',

	requires: [
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.layout.container.Table',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.resource.localization.LocalizationDetailOTOModel',
		'PSAFS.view.resource.localizationDialog.LocalizationDialogController',
		'PSAFS.view.resource.localizationDialog.LocalizationDialogModel'
	],

	viewModel: { type: 'psafsLocalizationDialogModel' },
	controller: /*  */ 'psafsLocalizationDialogController',

	width: 600,
	closable: false,
	constrain: true,
	modal: true,
	modeHolder: true,
	validateOnShow: true,
	bind: {
		mode: '{dialogMode}'
	},
	title: PSAFS.i18n.text.admin.paymentTermLeadTimeType.localizationDialog.LocalizationDialog.TITLE,

	listeners: {
		render: 'onRefresh'
	},

	form: {
		xtype: 'bcFormPanel',
		markEditableFields: true,
		trackResetOnLoad: false,
		bindToRecord: 'dialogData',
		buttons: [
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEdit',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				hidden: true,
				bind: {
					permissionLevel: '{dialogData.localizationModificationPermissionLevel}'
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
			labelWidth: 100,
			align: 'left',
			margin: '3 0 0 0',
		},
		items: [
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.admin.paymentTermLeadTimeType.localizationDialog.defaultValue.LABEL,
				metadata: PSAFS.modelGen.resource.localization.LocalizationDetailOTOModel.metadata.defaultValue,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll
			},
			{
				xtype: 'container',
				reference: 'localizedValueListContainer',
				layout: {
					type: 'table',
					columns: 2
				},
				items: []
			}
		]
	}
});