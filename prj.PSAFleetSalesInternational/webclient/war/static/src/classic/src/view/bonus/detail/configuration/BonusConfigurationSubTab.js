/**
 * Bonus Configuration Sub Tab
 *
 * @author bretislav.kindl
 * @since 12.08.2021
 */
Ext.define('PSAFS.view.bonus.detail.configuration.BonusConfigurationSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsBonusConfigurationSubTab',

	mixins: ['BC.component.tab.mixin.SubTabMixin'],

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.NumberField',
		'BC.component.grid.GridPanel',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.grid.column.RowNumberer',
		'Ext.grid.feature.Summary',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.bonus.configuration.BonusCarModelItemOTOModel',
		'PSAFS.modelGen.bonus.configuration.BonusConfigurationDataOTOModel',
		'PSAFS.modelGen.bonus.configuration.BonusLevelOTOModel',
		'PSAFS.view.bonus.detail.configuration.BonusConfigurationSubTabController',
		'PSAFS.view.bonus.detail.configuration.BonusConfigurationSubTabViewModel'
	],

	uses: [
		'BC.utils.NumberUtils',
		'PSAFS.view.bonus.detail.configuration.BonusConfigurationNewCarModelDialog'
	],

	controller: 'psafsBonusConfigurationSubTabController',
	viewModel: { type: 'psafsBonusConfigurationSubTabViewModel' },

	title: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.TITLE,

	modeHolder: true,
	bind: {
		mode: '{subTabMode}'
	},

	lazyItems: [{ xtype: 'psafsBonusConfigurationNewCarModelDialog', lazyConfigName: 'bonusNewDialog' }],

	/**
	 * @event datachanged
	 * @param {PSAFS.bonus.base.BonusCreationResultOTO} arg
	 */





	tbar: [
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			bind: {
				permissionLevel: '{bonusConfigurationSubTabData.bonusConfigurationDataModificationPermissionLevel}'
			}
		}),
		PSAFS.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onEditCancel',
			hidden: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		})
	],

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'bonusConfigurationSubTabData',
			markEditableFields: true,
			layout: {
				type: 'hbox',
			},
			scrollable: true,
			fieldDefaults: {
				labelWidth: 160
			},
			items: [
				{
					xtype: 'fieldset',
					title: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.fieldset.title.CONDITIONS,
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					minWidth: 400,
					maxHeight: 340,
					items: [
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.BONUSTYPE,
							metadata: PSAFS.modelGen.bonus.configuration.BonusConfigurationDataOTOModel.metadata.bonusType
						},
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.BONUSCALCULATIONTYPE,
							metadata: PSAFS.modelGen.bonus.configuration.BonusConfigurationDataOTOModel.metadata.bonusCalculationType,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
							defaultBindProperty: 'selection',
							queryCaching: false,
							forceSelection: true,
							allowBlank: false, //temporal fix
							listeners: {
								change: 'onBonusCalculationTypeChange'
							},
							bind: {
								store: '{calculationTypeStore}'
							}
						},
						{
							xtype: 'bcGridPanel',
							enableColumnMove: false,
							enableColumnHide: false,
							enableColLock: false,
							enableColumnResize: false,
							minHeight: 130,
							width: 370,
							padding: '10 0 0 0',
							scrollable: true,
							border: true,
							reference: 'bonusLevelGrid',
							viewConfig: {
								overflowX: 'hidden'
							},
							plugins: [{
								ptype: 'bcCellEditingPlugin',
								clicksToEdit: 1,
								listeners: {
									beforeedit: 'onBeforeBonusLevelCellEdit',
									edit: 'onBonusLevelCellEdit'
								}
							}],
							bind: {
								store: '{bonusLevelStore}',
								selection: '{selectedBonusLevelItem}'
							},
							tbar: [
								PSAFS.component.Button.createButtonNew({
									text: undefined,
									handler: 'onNewBonusLevel',
									modeBehavior: null,
									hidden: true,
									bind: {
										behavior: '{bonusLevelGridCreateButtonBehaviour}'
									}
								}),
								PSAFS.component.Button.createButtonDelete({
									text: undefined,
									handler: 'onRemoveBonusLevel',
									modeBehavior: null,
									hidden: true,
									bind: {
										behavior: '{bonusLevelGridDeleteButtonBehaviour}'
									}
								})
							],

							columns: function () {
								const m = PSAFS.modelGen.bonus.configuration.BonusLevelOTOModel.metadata,
									getCol = BC.utils.ClassicGridUtils.getColumnByType;

								return [
									getCol({
										text: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelGrid.BONUSLEVELNAME,
										tooltip: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelGrid.BONUSLEVELNAME_TOOLTIP,
										metadata: m.bonusLevelName,
										cellTooltip: true,
										align: 'center',
										width: 75,
									}),
									getCol({
										text: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelGrid.VOLUMEFROM,
										tooltip: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelGrid.VOLUMEFROM_TOOLTIP,
										metadata: m.volumeFrom,
										renderer: 'bonusLevelVolumeFromRenderer',
										cellTooltip: true,
										align: 'center',
										editor: {
											xtype: 'bcNumberField',
											height: 22,
											minValue: 0,
											fieldStyle: 'text-align:right;'
										},
										width: 105
									}),
									getCol({
										text: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelGrid.VOLUMETO,
										tooltip: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelGrid.VOLUMETO_TOOLTIP,
										metadata: m.volumeTo,
										renderer: 'bonusLevelVolumeToColumnRenderer',
										cellTooltip: true,
										align: 'center',
										editor: {
											xtype: 'bcNumberField',
											height: 22,
											minValue: 0,
											fieldStyle: 'text-align:right;'
										},
										width: 105
									}),
									getCol({
										text: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelGrid.BONUSVALUE,
										tooltip: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelGrid.BONUSVALUE_TOOLTIP,
										metadata: m.bonusValue,
										renderer: 'bonusLevelValueColumnRenderer',
										cellTooltip: true,
										align: 'center',
										editor: {
											xtype: 'bcNumberField',
											minValue: 0,
											fieldStyle: 'text-align:right;',
											height: 22
										},
										width: 80
									})
								]
							}
						}
					]
				},
				{
					xtype: 'container',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					padding: '0 0 0 15',
					width: 925,
					items: [
						{
							xtype: 'fieldset',
							title: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.fieldset.title.BONUS_STATUS,
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							fieldDefaults: {
								labelWidth: 250,
								width: 350,
								//fieldStyle: 'font-weight: bolder; text-align: right;',
							},

							items: [
								{
									xtype: 'box',
									margin: '15 0',
									bind: {
										html: '{bonusStatusBoxText}'
									}
								},
								{
									xtype: 'container',
									layout: {
										type: 'hbox'
									},
									items: [
										{
											xtype: 'bcNumberField',
											fieldStyle: 'font-weight: bolder; text-align: right;',
											fieldLabel: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.TOTALTARGETVOLUME,
											metadata: PSAFS.modelGen.bonus.configuration.BonusConfigurationDataOTOModel.metadata.totalTargetVolume,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											listeners: {
												change: 'onTotalTargetVolumeChange'
											}
										},
										{
											xtype: 'bcDisplayField',
											width: 50,
											padding: '0 10',
											value: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.CARS,
										}
									]
								},
								{
									xtype: 'container',
									layout: {
										type: 'hbox'
									},
									items: [
										{
											xtype: 'bcDisplayField',
											fieldStyle: 'font-weight: bolder; text-align: right; padding-right: 6px;',
											fieldLabel: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.CURRENTVOLUME,
											metadata: PSAFS.modelGen.bonus.configuration.BonusConfigurationDataOTOModel.metadata.currentVolume
										},
										{
											xtype: 'bcDisplayField',
											width: 50,
											padding: '0 20 0 10',
											value: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.CARS,
										},
										{
											xtype: 'bcDisplayField',
											fieldStyle: 'font-weight: bolder; text-align: right; padding-right: 6px;',
											fieldLabel: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.CURRENTBONUSLEVELNAME,
											labelWidth: 110,
											width: 200,
											metadata: PSAFS.modelGen.bonus.configuration.BonusConfigurationDataOTOModel.metadata.currentBonusLevelName
										},
									]
								},
								{
									xtype: 'container',
									layout: {
										type: 'hbox'
									},
									items: [
										{
											xtype: 'bcDisplayField',
											fieldStyle: 'font-weight: bolder; text-align: right; padding-right: 6px;',
											fieldLabel: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.CURRENTPAIDVOLUME,
											metadata: PSAFS.modelGen.bonus.configuration.BonusConfigurationDataOTOModel.metadata.currentPaidVolume
										},
										{
											xtype: 'bcDisplayField',
											width: 50,
											padding: '0 10',
											value: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.CARS,
										}
									]
								},
								{
									xtype: 'container',
									layout: {
										type: 'hbox'
									},
									bind: {
										permissionLevel: '{bonusConfigurationSubTabData.pricePerCarFieldPermissionLevel}'
									},
									items: [
										{
											xtype: 'bcNumberField',
											fieldLabel: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.PRICEPERCAR,
											metadata: PSAFS.modelGen.bonus.configuration.BonusConfigurationDataOTOModel.metadata.pricePerCar,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											fieldStyle: 'font-weight: bolder; text-align: right;',
											format: BC.utils.NumberUtils.formats.DECIMAL
										},
										{
											xtype: 'bcDisplayField',
											width: 50,
											padding: '0 10',
											metadata: PSAFS.modelGen.bonus.configuration.BonusConfigurationDataOTOModel.metadata.currencySymbol,
										}
									]
								},
								{
									xtype: 'container',
									layout: {
										type: 'hbox'
									},
									items: [

										{
											xtype: 'bcDisplayField',
											labelStyle: 'font-weight: bold;',
											fieldStyle: 'font-weight: bolder; text-align: right; padding-right: 6px;',
											fieldLabel: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.CURRENTPAIDAMOUNT,
											metadata: PSAFS.modelGen.bonus.configuration.BonusConfigurationDataOTOModel.metadata.currentPaidAmount,
											format: BC.utils.NumberUtils.formats.DECIMAL
										},
										{
											xtype: 'bcDisplayField',
											width: 50,
											padding: '0 10',
											metadata: PSAFS.modelGen.bonus.configuration.BonusConfigurationDataOTOModel.metadata.currencySymbol
										}
									]
								},
							]
						},
						{
							xtype: 'fieldset',
							title: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.fieldset.title.MODEL_INCLUSION,
							bind: {
								permissionLevel: '{bonusConfigurationSubTabData.viewBonusCarModelListPermissionLevel}'
							},
							layout: {
								type: 'vbox'
							},
							items: [
								{
									xtype: 'bcGridPanel',
									enableColumnMove: false,
									enableColumnHide: false,
									minHeight: 200,
									scrollable: true,
									margin: '15 0 0 0',
									width: 880,
									viewConfig: {
										overflowX: 'hidden'
									},
									plugins: [{
										ptype: 'bcCellEditingPlugin',
										clicksToEdit: 1,
										listeners: {
											beforeedit: 'onBeforeBonusCarModelCellEdit'
										}
									}],
									features: [{
										ftype: 'summary'
									}],
									border: true,
									reference: 'bonusCarModelGrid',
									bind: {
										store: '{bonusCarModelStore}',
										selection: '{selectedBonusCarModelItem}'
									},
									tbar: [
										PSAFS.component.Button.createButtonNew({
											text: undefined,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
											handler: 'onNewCarModel',
											hidden: true
										}),
										PSAFS.component.Button.createButtonDelete({
											text: undefined,
											handler: 'onCarModelRemove',
											reference: 'carModelGridDeleteButton',
											modeBehavior: null,
											hidden: true,
											bind: {
												behavior: '{bonusCarModelGridDeleteButtonBehaviour}'
											}
										})
									],
									columns: function () {
										const m = PSAFS.modelGen.bonus.configuration.BonusCarModelItemOTOModel.metadata,
											getCol = BC.utils.ClassicGridUtils.getColumnByType;

										return [
											{
												xtype: 'rownumberer'
											},
											getCol({
												text: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelItemGrid.CARMODELCODE,
												tooltip: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelItemGrid.CARMODELCODE_TOOLTIP,
												metadata: m.carModelCode,
												cellTooltip: true,
												width: 150,
											}),
											getCol({
												text: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelItemGrid.CARMODELNAME,
												tooltip: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelItemGrid.CARMODELNAME_TOOLTIP,
												metadata: m.carModelName,
												cellTooltip: true,
												width: 150,
											}),
											getCol({
												text: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelItemGrid.CARLINENAME,
												tooltip: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelItemGrid.CARLINENAME_TOOLTIP,
												metadata: m.carLineName,
												cellTooltip: true,
												width: 120,
											}),
											getCol({
												text: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelItemGrid.CARMODELTYPE,
												tooltip: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelItemGrid.CARMODELTYPE_TOOLTIP,
												metadata: m.carModelType,
												cellTooltip: true,
												width: 120
											}),
											getCol({
												text: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelItemGrid.TARGETVOLUME,
												tooltip: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelItemGrid.TARGETVOLUME_TOOLTIP,
												metadata: m.targetVolume,
												cellTooltip: true,
												renderer: 'targetVolumeRenderer',
												align: 'center',
												summaryType: 'sum',
												summaryRenderer: 'targetVolumeSummaryRenderer',
												editor: {
													xtype: 'bcNumberField',
													height: 22,
													fieldStyle: 'text-align:right;'
												},
												width: 80,
											}),
											getCol({
												text: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelItemGrid.CURRENTVOLUME,
												tooltip: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelItemGrid.CURRENTVOLUME_TOOLTIP,
												metadata: m.currentVolume,
												summaryType: 'sum',
												cellTooltip: true,
												width: 80,
											}),
											getCol({
												text: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelItemGrid.CURRENTPAIDVOLUME,
												tooltip: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelItemGrid.CURRENTPAIDVOLUME_TOOLTIP,
												metadata: m.currentPaidVolume,
												summaryType: 'sum',
												cellTooltip: true,
												width: 80,
											})
										]
									}
								}
							]
						}
					]
				}
			]
		}
	],


	/**
	 *
	 * @param {String} columnName
	 * @param {String} columnLabel
	 * @return {Ext.grid.column.Column}
	 */
	getDynamicBonusLevelColumnConfig: function (columnName, columnLabel) {
		var columnMetadata = Ext.clone(PSAFS.modelGen.bonus.configuration.BonusLevelOTOModel.metadata.bonusValue);
		columnMetadata.name = columnName;

		return BC.utils.ClassicGridUtils.getColumnByType({
			metadata: columnMetadata,
			text: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationSubTab.conditionsBonusLevelItemGrid.BONUSVALUENAME + ' ' + columnLabel,
			renderer: 'bonusCarModelValueColumnRenderer',
			align: 'center',
			menuDisabled: true,
			sortable: false,
			width: 80,
			isBonusLevelColumn: true
		});
	}
});