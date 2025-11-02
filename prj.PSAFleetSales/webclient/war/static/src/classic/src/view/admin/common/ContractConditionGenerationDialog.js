/**
 * ContractConditionGenerationDlg
 *
 * @author Sreeraj Rajappan
 * @since 14-08-2018
 */
Ext.define('PSAFS.view.admin.common.ContractConditionGenerationDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsContractConditionGenerationDialog',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.BehaviorUtils',
		'Ext.form.FieldContainer',
		'Ext.form.field.Display',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.form.panel.MultiSelector',
		'PSAFS.i18n',
		'PSAFS.view.admin.common.ContractConditionGenerationDialogController',
		'PSAFS.view.admin.common.ContractConditionGenerationDialogViewModel'
	],

	viewModel: { type: 'psafsContractConditionGenerationDialogViewModel' },
	controller: 'psafsContractConditionGenerationDialogController',

	closable: false,
	constrain: true,
	modal: true,
	modeHolder: true,
	autoForceMode: true,
	validateOnShow: true,
	resetOnShow: true,

	width: 565,

	title: PSAFS.i18n.text.admin.model.detail.btn.text.CONTRACT_CONDITION_TEMPLATE_GENERATION,

	listeners: {
		show: 'onShow'
	},

	form: {
		xtype: 'bcFormPanel',
		margin: 0,
		padding: 0,
		markEditableFields: true,
		trackResetOnLoad: true,
		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onContractConditionGenDialogOk',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onContractConditionGenDialogClose',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			})
		],

		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		defaults: {
			margin: '5 0 0 0',
			labelWidth: 140
		},
		items: [
			{
				xtype: 'bcKeyValueCombo',
				width: 437,
				maxWidth: 437,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				fieldLabel: PSAFS.i18n.text.admin.model.detail.dlg.label.TEMPLATE_TYPE,
				allowBlank: false,
				bind: {
					store: '{templateTypeListStore}',
					selection: '{selectedTemplateType}'
				}
			},
			{
				xtype: 'fieldcontainer',
				layout: {
					type: 'hbox',
					align: 'top'
				},
				items: [
					{
						xtype: 'displayfield',
						margin: '5 0 0 0',
						allowBlank: false,
						width: 145,
						fieldLabel: PSAFS.i18n.keys.admin.model.detail.btn.text.CONTRACT_TYPE
					},
					{
						xtype: 'psafsMultiSelector',
						width: 400,
						maxHeight: 200,
						allowBlank: false,
						fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						selectToolConfig: PSAFS.component.Button.createButtonChoose({
							handler: function () {
								this.lookupController().onShowSearchContractTypeList(this);
							},
							padding: '5 7',
							cls: 'multi-selector-btn-static'
						}),
						search: {
							field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
							bind: {
								store: '{availableCustomerContractTypeListStore}'
							}
						},
						bind: {
							store: '{selectedCustomerContractTypeListStore}',
							modeBehavior: '{carDesignAttrModeBehaviour}',
							selection: '{selectedContractTypeList}'
						}
					}
				]
			}
		]
	}
});
