/**
 * correction Planning Parameter Detail Dialog
 *
 * @author jaroslav.rulisek
 * @since 29.07.2021
 */
Ext.define('SDBP.view.admin.parameter.correction.detail.CorrectionPlanningParameterDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.sdbpCorrectionPlanningParameterDetailDialog',

	mixins: [SDBP.component.admin.parameter.ProcessResponsePlanningParameterMixin],

	requires: [
		'BC.component.Button',
		'BC.component.form.CheckBox',
		'BC.component.form.ComboBox',
		'BC.component.form.DateField',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.NumberField',
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.component.grid.GridPanel',
		'BC.component.multiselector.MultiSelector',
		'BC.component.multiselector.MultiSelectorSearch',
		'BC.i18n',
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.BehaviorUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.form.Label',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.panel.Panel',
		'Ext.toolbar.Fill',
		'SDBP.EnumMetadata',
		'SDBP.component.MultiSelectorTreeSearch',
		'SDBP.component.multiselector.MultiSelectorSearch.ListMultiSelectorSearchWithAdd',
		'SDBP.i18n',
		'SDBP.modelGen.admin.planning.CorrectionPlanningParameterDetailOTOModel',
		'SDBP.modelGen.admin.planning.NadinActionKeyValueOTOModel',
		'SDBP.view.admin.parameter.correction.detail.CorrectionPlanningParameterDetailDialogController',
		'SDBP.view.admin.parameter.correction.detail.CorrectionPlanningParameterDetailDialogViewModel',
		'SDBP.view.admin.parameter.correction.detail.CorrectionPlanningParameterHistoryDialog'
	],

	uses: [
		'SDBP.modelGen.customer.CustomerCategorySelectableTreeItemOTOModel'
	],

	viewModel: { type: 'sdbpCorrectionPlanningParameterDetailDialogViewModel' },
	controller: 'sdbpCorrectionPlanningParameterDetailDialogController',

	modeHolder: true,
	bind: {
		mode: '{dialogMode}',
		title: SDBP.i18n.text.view.admin.parameter.correction.detail.CorrectionPlanningParameterDetailDialog.TITLE + '{detailData.correctionPlanningParameterCode}'
	},

	margin: 0,
	padding: 0,

	width: 680,
	closable: false,
	constrain: true,
	modal: true,

	lazyItems: [{
		xtype: 'sdbpCorrectionPlanningParameterHistoryDialog',
		lazyConfigName: 'correctionPlanningParameterHistoryDialog'
	}],


	planningParameterDefinitionType: SDBP.EnumMetadata.planning.parameter.PlanningParameterDefinitionType.constants.CORRECTION.name,

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'detailData',
		markEditableFields: true,
		trackResetOnLoad: false,
		bind: {
			fieldDescriptorList: '{detailData.fieldDescriptorList}'
		},
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		defaults: {
			labelWidth: 220,
			margin: '0 0 12 0',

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
			BC.component.Button.createButtonCopy({
				handler: 'onBtnCopy',
				text: SDBP.i18n.text.BASELINEBUDGETBROWSETAB_BTN_COPY_BUDGETRAHMEN_KOPIEREN,
				bind: {
					modeBehavior: '{mbBtnCopy}',
				}
			}),
			BC.component.Button.createButtonDetail({
				handler: 'onHistoryBtnClick',
				iconCls: 'btn-icon-history',
				text: SDBP.i18n.text.view.admin.parameter.correction.detail.CorrectionPlanningParameterDetailDialog.button.HISTORY,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			}),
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
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: SDBP.i18n.text.view.admin.parameter.correction.detail.CorrectionPlanningParameterDetailDialog.field.PARAMETERDISCRIMINATOR,
				metadata: SDBP.modelGen.admin.planning.CorrectionPlanningParameterDetailOTOModel.metadata.parameterDiscriminator,
				enumName: SDBP.EnumMetadata.planning.parameter.PlanningParameterDiscriminator.systemName,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				forceSelection: true,
				editable: false
			},
			{
				xtype: 'fieldcontainer',
				fieldLabel: SDBP.i18n.text.AKTIONSKENNZEICHEN_NADIN1,
				bind: { behavior: '{nadinActionMultiselectorBehavior}' },
				hidden: true,
				items: [
					{
						xtype: 'bcMultiSelector',
						fieldName: SDBP.modelGen.admin.planning.NadinActionKeyValueOTOModel.metadata.text.name,
						metadata: SDBP.modelGen.admin.planning.CorrectionPlanningParameterDetailOTOModel.metadata.nadinActionList,
						bind: {
							store: '{nadinActionListStore}'
						},
						scrollable: 'y',
						selectToolConfig: BC.component.Button.createButtonChoose({
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
							formLine: true,
							handler: function (button) {
								button.up('bcMultiSelector').onShowSearch.call(button.up('bcMultiSelector'));
								button.lookupController().getStore('nadinActionListSearchStore').reload();
							}
						}),
						search: {
							xtype: 'sdbpListMultiSelectorSearchWithAdd',
							field: SDBP.modelGen.admin.planning.NadinActionKeyValueOTOModel.metadata.text.name,
							listeners: {
								newItem: 'onNewItem'
							},

							bind: {
								store: '{nadinActionListSearchStore}'
							}
						},
						height: 150
					},
				]
			},
			{
				xtype: 'fieldcontainer',
				fieldLabel: SDBP.i18n.text.VERKAUFSKATEGORIE,
				bind: { behavior: '{customerCategoryMultiselectorBehavior}' },
				hidden: true,
				items: [

					{
						xtype: 'bcMultiSelector',
						reference: 'customerCategoryMultiSelector',
						fieldName: 'text',
						emptyText: BC.i18n.text.common.msg.noDataAvailableInGrid.TEXT,
						flex: 1,
						selectToolConfig: BC.component.Button.createButtonChoose({
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
							formLine: true,
							handler: function () {
								this.lookupController().onShowSearchCustomerCategory(this);
							}
						}),

						/** @param {SDBP.modelGen.planning.monetary.action.AvailableCustomerCategoryItemOTOModel} searchRec */
						convertSearchRecord: function (searchRec) {
							let data = {
								id: searchRec.getId(),
								text: searchRec.get('customerCategoryName')
							};
							return this.getStore().getModel().create(data);
						},
						search: {
							xtype: 'sdbpMultiSelectorTreeSearch',
							field: SDBP.modelGen.customer.CustomerCategorySelectableTreeItemOTOModel.metadata.customerCategoryName.name,
							width: 370,
							bind: {
								store: '{customerCategorySearchStore}'
							}
						},
						bind: {
							store: '{customerCategoryStore}'
						},
						height: 150
					}
				]
			},
			{
				xtype: 'fieldcontainer',
				fieldLabel: SDBP.i18n.text.VIEW_ADMIN_PARAMETER_CORRECTION_DETAIL_CORRECTIONPLANNINGPARAMETERDETAILDIALOG_FIELDSET_PR_CODES_PR_CODE,
				bind: { behavior: '{prCodeCodeMultiselectorBehavior}' },
				hidden: true,
				items: [
					{
						xtype: 'bcMultiSelector',
						fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
						valueField: 'text',
						displayField: 'text',
						metadata: SDBP.modelGen.admin.planning.CorrectionPlanningParameterDetailOTOModel.metadata.prCodeList,
						bind: {
							store: '{prCodeListStore}'
						},
						scrollable: 'y',
						selectToolConfig: BC.component.Button.createButtonChoose({
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
							formLine: true,
							handler: function (button) {
								button.up('bcMultiSelector').onShowSearch.call(button.up('bcMultiSelector'));
								button.lookupController().getStore('prCodeListSearchStore').reload();
							}
						}),
						search: {
							xtype: 'bcMultiSelectorSearch',
							field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
							bind: {
								store: '{prCodeListSearchStore}'
							}
						},
						height: 150
					},
				]
			},
			{
				xtype: 'fieldcontainer',
				fieldLabel: EXT.i18n.Localizator.createKey("SDBP.i18n", "$$view.admin.parameter.correction.detail.CorrectionPlanningParameterDetailDialog.fieldLabel.modellModellerweiterung||Modell/Modellerweiterung##"),
				bind: { behavior: '{carModelConditionBehavior}' },
				hidden: true,
				border: true,

				items: [
					{
						xtype: 'panel',
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						flex: 1,
						border: 1,
						items: [
							{
								xtype: 'container',
								layout: {
									type: 'hbox',
									align: 'stretch'
								},
								flex: 1,
								margin: '0 0 10 0',
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
								items: [{
									xtype: 'bcTextField',
									defaultBindProperty: null,
									enforceMaxLength: true,
									emptyText: '******',
									maxLength: 6,
									width: 70,
									bind: {
										value: '{modelCodeMask}'
									},
									listeners: {
										blur: field => {
											let value = field.getValue();
											field.setValue(value.concat(Ext.String.repeat('*', 6 - value.length)));
										}
									}
								}, {
									xtype: 'label',
									margin: '5',
									style: 'font-size: 16px;',
									text: '/'
								}, {
									xtype: 'bcTextField',
									defaultBindProperty: null,
									enforceMaxLength: true,
									emptyText: '***',
									maxLength: 3,
									width: 40,
									bind: {
										value: '{modelExtensionCodeMask}'
									},
									listeners: {
										blur: field => {
											let value = field.getValue();
											field.setValue(value.concat(Ext.String.repeat('*', 3 - value.length)));
										}
									}
								}]
							},
							{
								xtype: 'container',
								layout: {
									type: 'hbox',
									align: 'stretch'
								},
								flex: 1,
								defaults: {
									xtype: 'bcGridPanel',
									border: true,
									flex: 1,
									maxHeight: 200,
									scrollable: true,
									columns: [{
										flex: 1,
										renderer: function (value, metadata, record) {
											let data = record.getData();
											return data.text;
										}
									}]
								},
								items: [{
									tbar: [{
										xtype: 'label',
										text: EXT.i18n.Localizator.createKey("SDBP.i18n", "$$view.admin.parameter.correction.detail.CorrectionPlanningParameterDetailDialog.label.einschlüsse||Einschlüsse##"),
									}, {
										xtype: 'button',
										tooltip: EXT.i18n.Localizator.createKey("SDBP.i18n", "$$view.admin.parameter.correction.detail.CorrectionPlanningParameterDetailDialog.button.removePattern.tooltip||Remove selected patttern from the list##"),
										iconCls: 'fa fa-minus',
										id: 'btnIncludePatternRemove',
										formLine: true,
										bind: {
											behavior: '{includePatternRemoveBehavior}'
										},
										handler: 'onPatternRemove'
									}, {
										xtype: 'button',
										tooltip: EXT.i18n.Localizator.createKey("SDBP.i18n", "$$view.admin.parameter.correction.detail.CorrectionPlanningParameterDetailDialog.button.addPattern.tooltip||Add patttern to the list##"),
										iconCls: 'fa fa-plus',
										id: 'btnIncludePatternAdd',
										formLine: true,
										bind: {
											behavior: '{patternAddBehavior}'
										},
										handler: 'onPatternAdd'
									}],
									bind: {
										store: '{includedCarModelPatternListStore}',
										selection: '{includedCarModelPatternSelection}'
									}
								}, {
									tbar: [{
										xtype: 'label',
										text: EXT.i18n.Localizator.createKey("SDBP.i18n", "$$view.admin.parameter.correction.detail.CorrectionPlanningParameterDetailDialog.label.ausschlüsse||Ausschlüsse##"),
									}, {
										xtype: 'button',
										tooltip: EXT.i18n.Localizator.createKey("SDBP.i18n", "$$view.admin.parameter.correction.detail.CorrectionPlanningParameterDetailDialog.button.removePattern.tooltip||Remove selected patttern from the list##"),
										iconCls: 'fa fa-minus',
										formLine: true,
										bind: {
											behavior: '{excludePatternRemoveBehavior}'
										},
										handler: 'onPatternRemove'
									}, {
										xtype: 'button',
										tooltip: EXT.i18n.Localizator.createKey("SDBP.i18n", "$$view.admin.parameter.correction.detail.CorrectionPlanningParameterDetailDialog.button.addPattern.tooltip||Add patttern to the list##"),
										iconCls: 'fa fa-plus',
										formLine: true,
										bind: {
											behavior: '{patternAddBehavior}'
										},
										handler: 'onPatternAdd'
									}],
									bind: {
										store: '{excludedCarModelPatternListStore}',
										selection: '{excludedCarModelPatternSelection}'
									}
								}]
							}
						]
					}
				]
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: SDBP.i18n.text.VIEW_ADMIN_PARAMETER_CORRECTION_DETAIL_CORRECTIONPLANNINGPARAMETERDETAILDIALOG_FIELD_PARAMETERTYPE_PERIODE,
				enumName: SDBP.EnumMetadata.planning.parameter.PlanningParameterType.systemName,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				forceSelection: true,
				editable: false,
				metadata: SDBP.modelGen.admin.planning.CorrectionPlanningParameterDetailOTOModel.metadata.parameterType
			},

			{
				xtype: 'fieldcontainer',
				fieldLabel: SDBP.i18n.text.VIEW_ADMIN_PARAMETER_CORRECTION_DETAIL_CORRECTIONPLANNINGPARAMETERDETAILDIALOG_FIELD_CORRECTIONINDAYS_EINFLUSS,
				layout: 'hbox',
				defaults: {
					margin: '0 5 0 0'
				},
				items: [
					{
						xtype: 'bcComboBox',
						hideLabel: true,
						forceSelection: true,
						editable: false,
						width: '4em',
						defaultBindProperty: null,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						store: {
							fields: ['text', 'id'],
							data: [
								{ text: '+', id: 1 },
								{ text: '-', id: -1 }
							]
						},
						bind: {
							selection: '{correctionInDaysMultiplikator}'
						}
					},
					{
						xtype: 'bcNumberField',
						hideLabel: true,
						metadata: SDBP.modelGen.admin.planning.CorrectionPlanningParameterDetailOTOModel.metadata.correctionInDays,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
					}
				]
			},


			{
				xtype: 'bcDateField',
				fieldLabel: SDBP.i18n.text.VIEW_ADMIN_PARAMETER_CORRECTION_DETAIL_CORRECTIONPLANNINGPARAMETERDETAILDIALOG_FIELD_VALIDSINCE_GULTIG_AB,
				metadata: SDBP.modelGen.admin.planning.CorrectionPlanningParameterDetailOTOModel.metadata.validSince,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				bind: {
					fieldLabel: '{validSinceLabel}'
				}
			},
			{
				xtype: 'bcDateField',
				fieldLabel: SDBP.i18n.text.VIEW_ADMIN_PARAMETER_CORRECTION_DETAIL_CORRECTIONPLANNINGPARAMETERDETAILDIALOG_FIELD_VALIDUNTIL_GULTIG_BIS,
				metadata: SDBP.modelGen.admin.planning.CorrectionPlanningParameterDetailOTOModel.metadata.validUntil,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				bind: {
					fieldLabel: '{validUntilLabel}',
					minValue: '{detailData.' + SDBP.modelGen.admin.planning.CorrectionPlanningParameterDetailOTOModel.metadata.validSince.name + '}'
				}
			},

			{
				xtype: 'bcTextArea',
				fieldLabel: SDBP.i18n.text.BEMERKUNG,
				metadata: SDBP.modelGen.admin.planning.CorrectionPlanningParameterDetailOTOModel.metadata.description,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: SDBP.i18n.text.AKTIV,
				margin: '0 0 0 0',
				metadata: SDBP.modelGen.admin.planning.CorrectionPlanningParameterDetailOTOModel.metadata.active,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
			}
		]
	},

	/**
	 *
	 * @param {String} mode - item of BC.utils.BehaviorUtils.modes
	 * @param {String} [correctionPlanningParameterId]
	 */
	initDialog: function (mode, correctionPlanningParameterId = null) {
		const vm = this.lookupViewModel();
		vm.set('dialogMode', mode);
		vm.set('correctionPlanningParameterId', correctionPlanningParameterId);
		this.getController().onRefresh();
		this.show();
	}
});