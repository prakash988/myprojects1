/**
 * PromoteAction BaseData SubTab
 *
 * @author vivek.gn
 * @since 8/2/2019
 */
Ext.define('SDBP.view.planning.monetary.baseData.PromoteActionBaseDataSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdbpPromoteActionBaseDataSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.form.DateField',
		'BC.component.form.DateField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextField',
		'BC.component.form.TextField',
		'BC.modelGen.KeyValueOTOModel',
		'BC.modelGen.LocalizedEnumOTOModel',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.DateUtils',
		'BC.utils.NumberUtils',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.form.Label',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDBP.component.RadioGroup',
		'SDBP.component.planning.monetary.baseData.PromoteActionCondition',
		'SDBP.component.planning.monetary.baseData.PromoteActionTypeRadioGroup',
		'SDBP.component.planning.monetary.baseData.multiselector.GroupListMultiSelectorSearch',
		'SDBP.component.planning.monetary.baseData.multiselector.ListMultiSelectorSearch',
		'SDBP.component.planning.monetary.baseData.multiselector.TreeMultiSelectorSearch',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.PromoteActionBaseDataOTOModel',
		'SDBP.modelGen.planning.monetary.action.PromoteActionVersionBaseDataOTOModel',
		'SDBP.view.planning.monetary.baseData.PromoteActionBaseDataSubTabController',
		'SDBP.view.planning.monetary.baseData.PromoteActionBaseDataSubTabViewModel'
	],

	uses: [
		'SDBP.view.planning.monetary.PromoteActionDetailTab'
	],

	viewModel: { type: 'sdbpPromoteActionBaseDataSubTabViewModel' },
	controller: /*  */ 'sdbpPromoteActionBaseDataSubTabController',

	title: SDBP.i18n.text.STAMMDATEN,
	modeHolder: true,
	bind: {
		mode: '{slaveTabMode}'
	},
	listeners: {
		save: 'onSave',            //command!!!,
		render: 'onRefresh'
	},
	layout: {
		type: 'hbox'
	},
	dockedItems: [{
		xtype: 'toolbar',
		dock: 'top',
		bind: {
			hidden: '{!modificationBehaviour.visible}'
		},
		items: [
			BC.component.Button.createButtonEdit({
				handler: 'onEdit',
				bind: {
					modeBehavior: '{ promoteActionVersionModificationPermission }'

				}
			}),
			BC.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly

			}),
			BC.component.Button.createButtonCancel({
				handler: 'onEditCancel',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
			}),
			BC.component.Button.createButtonCopy({
				handler: 'onCopy',
				text: SDBP.i18n.text.FODERAKTION_KOPIEREN,
				bind: {
					modeBehavior: '{ promoteActionCopyPermission }'
				}
			}),
			BC.component.Button.createButtonNew({
				handler: 'onNewVersionCreate',
				text: SDBP.i18n.text.NEUE_VERSION_ERSTELLEN,
				bind: {
					modeBehavior: '{ promoteActionVersionCreationPermission }'
				}
			}),
			BC.component.Button.createButtonCopy({
				handler: 'onVersionCopy',
				text: SDBP.i18n.text.VERSION_KOPIEREN,
				bind: {
					modeBehavior: '{ promoteActionVersionCopyingPermission }'
				}
			})
		]
	}],
	items: [
		{
			xtype: 'container',
			layout: {
				type: 'hbox'
			},
			autoScroll: true,
			height: '100%',
			width: '100%',
			margin: '10 16 0 16',
			items: [
				{
					xtype: 'bcFormPanel',
					markEditableFields: true,
					bindToRecord: 'promoteActionBaseDataRecord',
					bodyStyle: { "background-color": "white" },
					reference: 'promoteActionBaseDataFormPanel',
					fieldDefaults: {
						labelWidth: 150,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						margin: '10 0 0 0'
					},
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					maxWidth: 760,
					bodyPadding: 0,
					bind: {
						fieldDescriptorList: '{promoteActionFieldDescriptorList}'
					},
					items: [
						{
							xtype: 'fieldset',
							title: SDBP.i18n.text.STAMMDATEN_FODERACTION,
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							//padding: '5 10 10 10',
							items: [
								{
									xtype: 'container',
									layout: {
										type: 'hbox',
										align: 'stretch'
									},
									items: [
										{
											xtype: 'container',
											layout: {
												type: 'vbox',
												align: 'stretch'
											},
											items: [
												{
													xtype: 'bcTextField',
													fieldLabel: SDBP.i18n.text.NAME,
													metadata: SDBP.modelGen.planning.monetary.action.PromoteActionBaseDataOTOModel.metadata.promoteActionName,
													margin: '10 0 5 0'
												},
												{
													xtype: 'bcKeyValueCombo',
													listeners: {
														change: 'onPlanningYearComboSelect'
													},
													forceSelection: true,
													defaultBindProperty: 'selection',
													editable: false,
													metadata: SDBP.modelGen.planning.monetary.action.PromoteActionBaseDataOTOModel.metadata.planningYear,
													width: 250,
													fieldLabel: SDBP.i18n.text.PLANUNGSJAHR,
													bind: {
														store: '{planningYearStore}',
														modeBehavior: '{ planningYearModeBehavior }'
													},
													margin: '5 0 0 0'
												},
												{
													xtype: 'bcKeyValueCombo',
													fieldLabel: SDBP.i18n.text.MARKE,
													queryCaching: false,
													forceSelection: true,
													bind: {
														store: '{promoteActionCarBrandStore}',
														modeBehavior: '{carBrandModeBehavior}'
													},
													width: 250,
													metadata: SDBP.modelGen.planning.monetary.action.PromoteActionBaseDataOTOModel.metadata.promoteActionCarBrand,
													listeners: {
														change: 'onCarBrandComboSelect'
													}
												},
												{
													xtype: 'bcKeyValueCombo',
													fieldLabel: SDBP.i18n.text.BUDGETRAHMEN,
													queryCaching: false,
													forceSelection: true,
													modeBehavior: null,
													bind: {
														store: '{baselineBudgetStore}',
														behavior: '{baselineBudgetBehavior}'
													},
													width: 250,
													metadata: SDBP.modelGen.planning.monetary.action.PromoteActionBaseDataOTOModel.metadata.baselineBudget
												}
											]
										},
										{
											xtype: 'container',
											layout: {
												type: 'vbox',
												align: 'stretch'
											},
											margin: '0 0 0 50',
											flex: 1,
											items: [
												{
													xtype: 'sdbpRadioGroup',
													metadata: SDBP.modelGen.planning.monetary.action.PromoteActionBaseDataOTOModel.metadata.salesType,
													fieldLabel: SDBP.i18n.text.VERKAUFSART,
													dataPropertyName: BC.modelGen.LocalizedEnumOTOModel.metadata.id.name,
													bind: {
														availableData: '{promoteActionBaseDataRecord.availableSalesTypeList}',
														radioValue: '{promoteActionBaseDataRecord.salesType.id}',
														modeBehavior: '{salesTypeModeBehavior}'
													},
													defaults: {
														defaultBindProperty: null,
														bind: {
															modeBehavior: '{salesTypeModeBehavior}'
														}
													},
													labelStyle: 'vertical-align: top; padding-top: 5px;',
													labelWidth: 120,
													columns: 1
												},
												{
													xtype: 'sdbpRadioGroup',
													metadata: SDBP.modelGen.planning.monetary.action.PromoteActionBaseDataOTOModel.metadata.dataSourceType,
													fieldLabel: SDBP.i18n.text.VOLUMENBASIS,
													dataPropertyName: BC.modelGen.LocalizedEnumOTOModel.metadata.id.name,
													bind: {
														availableData: '{promoteActionBaseDataRecord.availableDataSourceTypeList}',
														radioValue: '{promoteActionBaseDataRecord.dataSourceType.id}',
														modeBehavior: '{dataSourceTypeModeBehavior}'
													},
													defaults: {
														defaultBindProperty: null,
														bind: {
															modeBehavior: '{dataSourceTypeModeBehavior}'
														}
													},
													labelStyle: 'vertical-align: top; padding-top: 5px;',
													labelWidth: 120,
													columns: 1,
													listeners: {
														change: function (thiEl, newVal, oldVal) {
															if ((thiEl.getMode() === BC.utils.BehaviorUtils.modes.edit || thiEl.getMode() === BC.utils.BehaviorUtils.modes.create) && !Ext.isEmpty(oldVal.id) && !Ext.isEmpty(newVal.id)) {
																this.lookupController().onDataSourceTypeChange();
															}
														}
													}
												}
											]
										}
									]
								}, {
									xtype: 'sdbpPromoteActionTypeRadioGroup',
									margin: '10 0 0 0',
									bind: {
										value: '{promoteActionBaseDataRecord.promoteActionTypeId}',
										carReletadPromoteActionTypeGroupList: '{promoteActionBaseDataRecord.availableCarRelatedPromoteActionTypeGroupList}',
										carUnreletadPromoteActionTypeGroupList: '{promoteActionBaseDataRecord.availableCarUnrelatedPromoteActionTypeGroupList}',
										promoteActionTypeModeBehavior: '{promoteActionTypeModeBehavior}'
									}
								}
							]
						}
					]
				},
				{
					xtype: 'bcFormPanel',
					markEditableFields: true,
					bindToRecord: 'promoteActionVersionBaseDataRecord',
					reference: 'promoteActionVersionBaseDataFormPanel',
					bodyStyle: { "background-color": "white" },
					fieldDefaults: {
						labelWidth: 150,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						margin: '10 0 0 0'
					},
					layout: {
						type: 'vbox'
					},
					maxWidth: 800,
					margin: '0 0 10 16',
					bodyPadding: 0,
					items: [
						{
							xtype: 'fieldset',
							bind: {
								title: SDBP.i18n.text.STAMMDATEN_PLANUNGVERSION
									+ "  " + '{promoteActionVersionBaseDataRecord.versionNumber}'
							},
							items: [
								{
									xtype: 'container',
									layout: 'hbox',
									items: [
										{
											xtype: 'bcDateField',
											fieldLabel: SDBP.i18n.text.LAUFZEIT_VON,
											width: 270,
											metadata: SDBP.modelGen.planning.monetary.action.PromoteActionVersionBaseDataOTOModel.metadata.validSince,
											format: BC.utils.DateUtils.formats.DATE_ONLY,
											bind: {
												minValue: '{fromMinDate}',
												maxValue: '{fromMaxDate}',
												modeBehavior: '{validTimePeriodModeBehavior}'
											},
											margin: '10 0 0 0'
										},
										{
											xtype: 'bcDateField',
											fieldLabel: SDBP.i18n.text.BIS,
											width: 150,
											metadata: SDBP.modelGen.planning.monetary.action.PromoteActionVersionBaseDataOTOModel.metadata.validUntil,
											format: BC.utils.DateUtils.formats.DATE_ONLY,
											labelWidth: 30,
											bind: {
												minValue: '{toMinDate}',
												maxValue: '{toMaxDate}',
												modeBehavior: '{validTimePeriodModeBehavior}'
											},
											margin: '10 0 0 50'
										}
									]
								},
								{
									xtype: 'bcKeyValueCombo',
									fieldLabel: SDBP.i18n.text.BASIS_VOLUMENPLANUNG,
									metadata: SDBP.modelGen.planning.monetary.action.PromoteActionVersionBaseDataOTOModel.metadata.volumeBasisVersion,
									bind: {
										store: '{volumeBasisVersionStore}',
										modeBehavior: '{volumeBasisVersionModeBehavior}'
									},
									queryCaching: false,
									matchFieldWidth: false,
									width: 470,
									margin: '10 0 0 0',
									listeners: {
										change: function (cmp, newVal, oldVal) {
											if (this.getMode() === BC.utils.BehaviorUtils.modes.edit && !Ext.isEmpty(oldVal)) {
												this.lookupController().onVolumeBasisComboChange();
											}
										}
									},
									tpl: Ext.create('Ext.XTemplate',
										'<table class="volumeBasisTable">',
										'<tr class="volumeBasisTableHeader">',
										'<th width="220px">{[SDBP.i18n.text.planning.promote.table.column.header.TEXT]}</th>',
										'<th width="120px">{[SDBP.i18n.text.planning.promote.table.column.header.TRADECOUNT]}</th>',
										'<th width="120px">{[SDBP.i18n.text.planning.promote.table.column.header.TOTALCOUNT]}</th>',
										'</tr>',
										'<tpl for=".">',
										'<tr class="x-boundlist-item">',
										'<td>{text}</td>',
										'<td align="center">{[this.formatCount(values.tradeCount)]}</td>',
										'<td align="center">{[this.formatCount(values.totalCount)]}</td>',
										'</tr>',
										'</tpl>',
										'</table>', {
											formatCount: function (count) {
												return BC.utils.CommonUtils.numberFormat(count, BC.utils.NumberUtils.formats.INTEGER);
											}
										}
									),
								},
								{
									xtype: 'container',
									layout: 'vbox',
									items: [
										{
											xtype: 'container',
											layout: 'hbox',
											items: [
												{
													xtype: 'sdbpPromoteActionCondition',
													label: SDBP.i18n.text.CARLINECODE,
													conditionSearch: {
														xtype: 'sdbpGroupListMultiSelectorSearch',
														width: 350,
														field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
														searchUrl: 'promoteAction/getAvailableCarModelList.json'
													},
													margin: '20 10 5 5',
													bind: {
														value: '{promoteActionVersionBaseDataRecord.carModelCondition}',
														extraParams: {
															planningYear: '{promoteActionBaseDataRecord.planningYear}',
															dataSourceType: '{promoteActionBaseDataRecord.dataSourceType}',
															volumeBasisVersion: '{promoteActionVersionBaseDataRecord.volumeBasisVersion}',
															promoteActionCarBrand: '{promoteActionBaseDataRecord.promoteActionCarBrand}'
														},
														componentsBehaviors: '{carModelConditionComponentBehaviors}'
													}
												},
												{
													xtype: 'sdbpPromoteActionCondition',
													label: SDBP.i18n.text.VETRIEBSKANAL,
													margin: '20 10 5 10',
													conditionSearch: {
														xtype: 'sdbpTreeMultiSelectorSearch',
														width: 350,
														field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
														searchUrl: 'promoteAction/getAvailableCustomerCategoryList.json'
													},
													bind: {
														value: '{promoteActionVersionBaseDataRecord.customerCategoryCondition}',
														extraParams: {
															planningYear: '{promoteActionBaseDataRecord.planningYear}',
															dataSourceType: '{promoteActionBaseDataRecord.dataSourceType}',
															volumeBasisVersion: '{promoteActionVersionBaseDataRecord.volumeBasisVersion}'
														},
														componentsBehaviors: '{customerCategoryConditionComponentBehaviors}'
													}
												}
											]
										},
										{
											xtype: 'sdbpPromoteActionCondition',
											label: SDBP.i18n.text.AKTIONSKENNZEICHEN_NADIN1,
											margin: '15 5 10 5',
											conditionSearch: {
												xtype: 'sdbpListMultiSelectorSearch',
												width: 350,
												field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
												searchUrl: 'promoteAction/getAvailableExternalActionList.json'
											},
											externalActionConditionLabel: {
												xtype: 'label',
												margin: '15 0 0 15',
												width: 260,
												text: SDBP.i18n.text.WERDEN_AUSSCHIEBLICH_ZUR_ERMITTLUNG_DES_VORLAUFS_IM_PLAN_IST_VERGLEICH_HERANGEZOGEN
											},
											bind: {
												value: '{promoteActionVersionBaseDataRecord.externalActionCondition}',
												extraParams: {
													planningYear: '{promoteActionBaseDataRecord.planningYear}',
													dataSourceType: '{promoteActionBaseDataRecord.dataSourceType}',
													volumeBasisVersion: '{promoteActionVersionBaseDataRecord.volumeBasisVersion}'
												},
												componentsBehaviors: '{externalActionConditionComponentBehaviors}'
											}
										}
									]
								}
							]
						}
					]
				}
			]
		}
	],

	getPromoteActionDetailConfig: function () {
		return { xtype: 'sdbpPromoteActionDetailTab' };
	}

});
