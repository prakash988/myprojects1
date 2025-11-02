/**
 * CarModelBrowseTab
 *
 * @author Sreeraj Rajappan
 * @since 28-06-2018
 */
Ext.define('PSAFS.view.admin.model.CarModelBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsCarModelBrowseTab',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'BC.utils.NumberUtils',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.component.grid.filter.MandantColumnFilter',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.CarModelBrowseViewOTOModel',
		'PSAFS.modelGen.admin.CarModelItemOTOModel',
		'PSAFS.view.admin.model.CarModelBrowseTabController',
		'PSAFS.view.admin.model.CarModelBrowseTabViewModel',
		'PSAFS.view.admin.model.CarModelDetailTab2',
		'PSAFS.view.admin.model.plugin.CarModelDefinitionFilterGridPlugin'
	],

	viewModel: { type: 'psafsCarModelBrowseTabViewModel' },
	controller: /*  */ 'psafsCarModelBrowseTabController',

	title: PSAFS.i18n.text.admin.model.title.CAR_MODEL,

	layout: 'fit',

	listeners: {
		activate: 'onActivateRefresh'
	},

	getCarModelDetailTabConfig: function () {
		return { xtype: 'psafsCarModelDetailTab2' };
	},

	// getCarModelDetailTabConfig: function () {
	// 	return { xtype: 'psafsCarModelDetailTab' };
	// },

	bbar: [
		'->',
		PSAFS.component.Button.createButtonNew({
			text: PSAFS.i18n.text.admin.model.btn.CREATE_CAR_MODEL,
			handler: 'onCreateCarModel',
			modeBehavior: null,
			bind: {
				behavior: '{createCarModelBtnBehavior}'
			}
		}),
		PSAFS.component.Button.createButtonDetail({
			handler: 'onBtnDetail',
			bind: {
				disabled: '{!selectedRecord}'
			}
		})
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfig}'
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onBtnDetail'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.admin.CarModelBrowseViewOTOModel.metadata.carModelListExportPermissionLevel.name
			},
			plugins: [
				{
					ptype: 'psafsSelectedFilterButtonsGridPlugin',
					paramName: 'carModelDefinitionType',
					bind: {
						selectedValue: '{carModelDefinitionType}'
					},
					doSelectedValueChanged: function (selectedValue, grid) {
						this.getCmp().lookupController().onSelectedValueChange(selectedValue, grid);
					}
				}
			],
			columns: function () {
				var metaData = PSAFS.modelGen.admin.CarModelItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType,
					reportColumn = getCol({
						text: PSAFS.i18n.text.admin.model.field.label.LCDV_CODES,
						tooltip: PSAFS.i18n.text.admin.model.field.label.LCDV_CODES,
						metadata: metaData.carModelVersionCode,
						cellTooltip: true,
						renderer: 'carModelVersionCodeRenderer'
					});

				return [
					getCol({
						text: PSAFS.i18n.text.MARKET,
						tooltip: PSAFS.i18n.text.MARKET,
						metadata: metaData.marketName,
						filter: {
							xtype: 'bcKeyValueCombo',
							forceSelection: true,
							bind: {
								store: '{marketNameStore}'
							}
						}
					}),
					getCol({
						text: PSAFS.i18n.text.BRAND,
						tooltip: PSAFS.i18n.text.BRAND,
						metadata: metaData.mandant,
						forceSelection: true,
						filter: {
							xtype: 'bcMandantColumnFilter',
							storeLoadUrl: 'admin/readAvailableFilterMandantListForCarModel.json'
						},
					}),
					getCol({
						text: PSAFS.i18n.text.common.column.text.ORIGIN_TYPE,
						tooltip: PSAFS.i18n.text.common.column.tooltip.ORIGIN_TYPE,
						metadata: metaData.originType,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true,
						align: 'center',
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							iconMapper: PSAFS.IconClassMap,
							matchFieldWidth: false,
							addEmptyValue: true
						}
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.IS_ACTIVE,
						tooltip: PSAFS.i18n.text.admin.model.field.label.IS_ACTIVE,
						metadata: metaData.isActive,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							triggerAction: 'all',
							forceSelection: true,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.STATE,
						tooltip: PSAFS.i18n.text.admin.model.field.label.STATE,
						metadata: metaData.state,
						cellTooltip: true,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.car.CarModelAttributeState.systemName,
							listConfig: {
								minWidth: 225
							},
							addEmptyValue: true
						}
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.SIGNIFICANT,
						tooltip: PSAFS.i18n.text.admin.model.field.label.SIGNIFICANT,
						metadata: metaData.significant,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							triggerAction: 'all',
							forceSelection: true,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.IS_USED,
						tooltip: PSAFS.i18n.text.admin.model.field.label.IS_USED,
						metadata: metaData.isUsed,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							triggerAction: 'all',
							forceSelection: true,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.YEAR,
						tooltip: PSAFS.i18n.text.admin.model.field.label.YEAR,
						format: BC.utils.NumberUtils.formats.NONE,
						metadata: metaData.year,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_CODE,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_CODE,
						metadata: metaData.carModelCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_NAME,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_NAME,
						metadata: metaData.carModelName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_LINE_CODE,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_LINE_CODE,
						metadata: metaData.carLineCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_LINE_NAME,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_LINE_NAME,
						metadata: metaData.carLineName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.COMMERCIAL_CAR_MODEL_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.tooltip.COMMERCIAL_CAR_MODEL_CONDITION,
						metadata: metaData.commercialCarModelCondition,
						renderer: 'carModelAttributeCellValueRenderer',
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.COMMERCIAL_CAR_MODEL_VERSION_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.tooltip.COMMERCIAL_CAR_MODEL_VERSION_CONDITION,
						metadata: metaData.commercialCarModelVersionCondition,
						renderer: 'carModelAttributeCellValueRenderer',
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.LOGISTIC_CAR_MODEL_VERSION_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.tooltip.LOGISTIC_CAR_MODEL_VERSION_CONDITION,
						metadata: metaData.logisticCarModelVersionCondition,
						renderer: 'carModelAttributeCellValueRenderer',
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_SERIE_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.tooltip.CAR_SERIE_CONDITION,
						metadata: metaData.carSerieCondition,
						renderer: 'carModelAttributeCellValueRenderer',
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_SPECIAL_SERIE_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.tooltip.CAR_SPECIAL_SERIE_CONDITION,
						metadata: metaData.carSpecialSerieCondition,
						renderer: 'carModelAttributeCellValueRenderer',
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_DESIGN_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_DESIGN_CONDITION,
						metadata: metaData.carDesignCondition,
						renderer: 'carModelAttributeCellValueRenderer',
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_BODY_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_BODY_CONDITION,
						metadata: metaData.carBodyCondition,
						renderer: 'carModelAttributeCellValueRenderer',
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_ENGINE_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_ENGINE_CONDITION,
						metadata: metaData.carEngineCondition,
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						renderer: 'carModelAttributeCellValueRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_GEAR_BOX_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_GEAR_BOX_CONDITION,
						metadata: metaData.carGearBoxCondition,
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						renderer: 'carModelAttributeCellValueRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.COUNTRY_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.COUNTRY_CONDITION,
						metadata: metaData.countryCondition,
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						renderer: 'carModelAttributeCellValueRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CUSTOMER_SEGMENT_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CUSTOMER_SEGMENT_CONDITION,
						metadata: metaData.customerSegmentCondition,
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						renderer: 'carModelAttributeCellValueRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_YEAR_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_YEAR_CONDITION,
						metadata: metaData.carModelYearCondition,
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						renderer: 'carModelAttributeCellValueRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_FUEL_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_FUEL_CONDITION,
						metadata: metaData.carFuelTypeCondition,
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						renderer: 'carModelAttributeCellValueRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.KATEGORIE,
						tooltip: PSAFS.i18n.text.KATEGORIE,
						metadata: metaData.carUtilizationCondition,
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						renderer: 'carModelAttributeCellValueRenderer',
						cellTooltip: true
					}),
					PSAFS.component.grid.ColumnFactory.createdByUserColumn(metaData.createdByUserName),
					PSAFS.component.grid.ColumnFactory.createdDateColumn(metaData.createdAt),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_TYPE1,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_TYPE,
						metadata: metaData.carModelType,
						renderer: function (val) {
							return Ext.isObject(val) ? val.text : val;
						},
						filter: {
							xtype: 'bcKeyValueCombo',
							addEmptyValue: true,
							store: {
								type: 'bcKeyValueStore',
								url: 'admin/readAvailableCarModelTypeListForFilter.json'
							}
						},
						cellTooltip: true
					}),
					PSAFS.component.grid.ColumnFactory.changedByUserColumn(metaData.changedByUserName),
					PSAFS.component.grid.ColumnFactory.changedDateColumn(metaData.changedAt),
					reportColumn
				]
			}  //columns end

		}  // browseGrid end
	]
});