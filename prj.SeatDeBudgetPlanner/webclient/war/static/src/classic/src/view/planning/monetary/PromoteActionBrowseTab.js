/**
 * PromoteAction BrowseTab
 *
 * @author vivek.gn
 * @since 7/31/2019
 */
Ext.define('SDBP.view.planning.monetary.PromoteActionBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpPromoteActionBrowseTab',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.NumberField',
		'BC.component.form.PrimitiveValueCombobox',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.FilterDateField',
		'BC.utils.ClassicGridUtils',
		'BC.utils.DateUtils',
		'BC.utils.NumberUtils',
		'Ext.toolbar.Fill',
		'SDBP.EnumMetadata',
		'SDBP.IconClassMap',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.PromoteActionItemOTOModel',
		'SDBP.view.planning.monetary.PromoteActionBrowseTabController',
		'SDBP.view.planning.monetary.PromoteActionBrowseTabViewModel',
		'SDBP.view.planning.monetary.PromoteActionDetailTab'
	],

	title: SDBP.i18n.text.FORDER_AKTIONEN,

	listeners: {
		activate: 'onActivateRefresh'
	},

	viewModel: { type: 'sdbpPromoteActionBrowseTabViewModel' },
	controller: 'sdbpPromoteActionBrowseTabController',
	bbar: [
		'->',
		BC.component.Button.createButtonNew({
			handler: 'onBtnNew',
			hidden: false,
			bind: {
				hidden: '{!createPromoteActionBehavior.visible}'
			}
		}),
		BC.component.Button.createButtonCopy({
			handler: 'onCopy',
			text: SDBP.i18n.text.FODERAKTION_KOPIEREN,
			bind: {
				behavior: '{ copyPromoteActionBehavior }'
			}
		}),
		BC.component.Button.createButtonDetail({
			handler: 'onBtnDetail',
			disabled: false,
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
			columns: function () {
				var m = SDBP.modelGen.planning.monetary.action.PromoteActionItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: SDBP.i18n.text.NAME_FORDERAKTION,
						tooltip: SDBP.i18n.text.NAME_FORDERAKTION,
						metadata: m.promoteActionName
					}),
					getCol({
						text: SDBP.i18n.text.CODE_FORDERAKTION,
						tooltip: SDBP.i18n.text.CODE_FORDERAKTION,
						metadata: m.promoteActionCode
					}),
					getCol({
						text: SDBP.i18n.text.PLANUNGSJAHR,
						tooltip: SDBP.i18n.text.PLANUNGSJAHR,
						metadata: m.year,
						format: BC.utils.NumberUtils.formats.NONE,
						filter: {
							xtype: 'bcPrimitiveValueCombobox',
							bind: {
								store: '{planningYearFilterStore}'
							},
							getSubmitValue: function () {
								if (this.getValue()) {
									return parseInt(this.getValue());
								}
							}
						}
					}),
					getCol({
						text: SDBP.i18n.text.TYP_FORDERUNG,
						tooltip: SDBP.i18n.text.TYP_FORDERAKTION,
						metadata: m.promoteActionTypeGroupName,
						filter: {
							xtype: 'bcPrimitiveValueCombobox',
							matchFieldWidth: false,
							bind: {
								store: '{getAvailableFilterPromoteActionTypeGroupNameListStore}'
							}
						}
					}),
					getCol({
						text: SDBP.i18n.text.DETAILTYP_FORDERUNG,
						tooltip: SDBP.i18n.text.DETAILTYP_FORDERAKTION,
						metadata: m.promoteActionTypeName,
						filter: {
							xtype: 'bcPrimitiveValueCombobox',
							matchFieldWidth: false,
							bind: {
								store: '{getAvailableFilterPromoteActionTypeNameListStore}'
							}
						}
					}),
					getCol({
						text: SDBP.i18n.text.BASIS_VOLUMENPLANUNG,
						tooltip: SDBP.i18n.text.VOLUMENBASIS,
						metadata: m.dataSourceType,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: SDBP.EnumMetadata.planning.DataSourceType.systemName,
							addEmptyValue: true
						}
					}),
					getCol({
						text: SDBP.i18n.text.VERKAUFSART,
						tooltip: SDBP.i18n.text.VERKAUFSART,
						metadata: m.salesType,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: SDBP.EnumMetadata.planning.monetary.PromoteActionSalesType.systemName,
							addEmptyValue: true
						}
					}),
					getCol({
						text: SDBP.i18n.text.VERSION,
						tooltip: SDBP.i18n.text.VERSION_DER_FORDERAKTION,
						metadata: m.versionNumber,
						filter: {
							xtype: 'bcNumberField',
							minValue: 1,
							maxValue: 999,
							getSubmitValue: function () {
								if (this.getValue()) {
									return parseInt(this.getValue());
								}
							}
						}
					}),
					getCol({
						text: SDBP.i18n.text.GULTIG_VON,
						tooltip: SDBP.i18n.text.FORDERAKTION_GULTIG_VON,
						filter: {
							xtype: 'bcFilterDateField',
							format: BC.utils.DateUtils.formats.DATE_ONLY
						},
						metadata: m.validSince
					}),
					getCol({
						text: SDBP.i18n.text.GULTIG_BIS,
						tooltip: SDBP.i18n.text.FORDERAKTION_GULTIG_BIS,
						filter: {
							xtype: 'bcFilterDateField',
							format: BC.utils.DateUtils.formats.DATE_ONLY
						},
						metadata: m.validUntil
					}),
					getCol({
						text: SDBP.i18n.text.CARLINECODE,
						tooltip: SDBP.i18n.text.CARLINECODE,
						metadata: m.carModelCodes,
						cellTooltip: true,
						filter: {
							xtype: 'bcPrimitiveValueCombobox',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							editable: false,
							bind: {
								store: '{getAvailableFilterCarModelCodeListStore}'
							}
						}
					}),
					getCol({
						text: SDBP.i18n.text.VERTRIEBSKANAL,
						tooltip: SDBP.i18n.text.VERTRIEBSKANAL,
						metadata: m.customerCategoryCodes,
						cellTooltip: true,
						filter: {
							xtype: 'bcPrimitiveValueCombobox',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							editable: false,
							matchFieldWidth: false,
							bind: {
								store: '{getAvailableFilterCustomerCategoryCodeListStore}'
							}
						}
					}),
					getCol({
						text: SDBP.i18n.text.AKTIONSKENNZEICHEN_NADIN,
						tooltip: SDBP.i18n.text.AKTIONSKENNZEICHEN_NADIN,
						metadata: m.externalActionNames,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.STATUS,
						tooltip: SDBP.i18n.text.STATUS_DER_VERSION,
						metadata: m.promoteActionVersionState,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: SDBP.EnumMetadata.planning.monetary.PromoteActionVersionState.systemName,
							addEmptyValue: true
						}
					}),
					getCol({
						text: SDBP.i18n.text.PUBL__VERSION_VORHANDEN,
						tooltip: SDBP.i18n.text.PUBLIZIERTE_VERSION_VORHANDEN,
						metadata: m.publishedVersionNumber,
						filter: {
							xtype: 'bcNumberField',
							minValue: 1,
							maxValue: 999,
							getSubmitValue: function () {
								if (this.getValue()) {
									return parseInt(this.getValue());
								}
							}
						}
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.PromoteActionBrowseTab.column.publishedAt.TEXT,
						tooltip: SDBP.i18n.text.view.planning.monetary.PromoteActionBrowseTab.column.publishedAt.TOOLTIP,
						metadata: m.publishedAt,
						filter: {
							xtype: 'bcFilterDateField',
							format: BC.utils.DateUtils.formats.DATE_ONLY
						},
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.PromoteActionBrowseTab.grid.column.FORECASTWITHPROGNOSISPLANNEDBUDGET,
						metadata: m.forecastWithPrognosisPlannedBudget,
						format: BC.utils.NumberUtils.formats.DECIMAL_EURO
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.PromoteActionBrowseTab.grid.column.FORECASTWITHPROGNOSISACTUALAMOUNT,
						metadata: m.forecastWithPrognosisActualAmount,
						format: BC.utils.NumberUtils.formats.DECIMAL_EURO
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.PromoteActionBrowseTab.grid.column.FORECASTWITHPROGNOSISAMOUNTEXPLOITATION,
						metadata: m.forecastWithPrognosisAmountExploitation,
						format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.PromoteActionBrowseTab.grid.column.FORECASTWITHPROGNOSISDELTAACTUALAMOUNT,
						metadata: m.forecastWithPrognosisDeltaActualAmount,
						format: BC.utils.NumberUtils.formats.DECIMAL_EURO
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.PromoteActionBrowseTab.grid.column.FORECASTWITHPROGNOSISAMOUNTTRAFFICLIGHT,
						metadata: m.forecastWithPrognosisAmountTrafficLight,
						iconMapper: SDBP.IconClassMap,
						iconOnly: true,
						align: 'center',
						filter: {
							iconMapper: SDBP.IconClassMap,
						}
					}),

					getCol({
						text: SDBP.i18n.text.view.planning.monetary.PromoteActionBrowseTab.grid.column.FORECASTWITHPROGNOSISPLANNEDCARCOUNT,
						metadata: m.forecastWithPrognosisPlannedCarCount,
						format: BC.utils.NumberUtils.formats.INTEGER
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.PromoteActionBrowseTab.grid.column.FORECASTWITHPROGNOSISACTUALCARCOUNT,
						metadata: m.forecastWithPrognosisActualCarCount,
						format: BC.utils.NumberUtils.formats.INTEGER
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.PromoteActionBrowseTab.grid.column.FORECASTWITHPROGNOSISCAREXPLOITATION,
						metadata: m.forecastWithPrognosisCarExploitation,
						format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.PromoteActionBrowseTab.grid.column.FORECASTWITHPROGNOSISDELTAACTUALCARCOUNT,
						metadata: m.forecastWithPrognosisDeltaActualCarCount,
						format: BC.utils.NumberUtils.formats.INTEGER
					}),
					getCol({
						text: SDBP.i18n.text.view.planning.monetary.PromoteActionBrowseTab.grid.column.FORECASTWITHPROGNOSISCARTRAFFICLIGHT,
						metadata: m.forecastWithPrognosisCarTrafficLight,
						iconMapper: SDBP.IconClassMap,
						iconOnly: true,
						align: 'center',
						filter: {
							iconMapper: SDBP.IconClassMap,
						}
					}),

					getCol({
						text: SDBP.i18n.text.ERSTELLT_DURCH,
						tooltip: SDBP.i18n.text.ERSTELLT_DURCH,
						metadata: m.createdByUserName
					}),
					getCol({
						text: SDBP.i18n.text.ERSTELLT_AM,
						tooltip: SDBP.i18n.text.ERSTELLT_AM,
						filter: {
							xtype: 'bcFilterDateField',
							format: BC.utils.DateUtils.formats.DATE_ONLY
						},
						metadata: m.createdAt
					}),
					getCol({
						text: SDBP.i18n.text.GEANDERT_DURCH,
						tooltip: SDBP.i18n.text.GEANDERT_DURCH,
						metadata: m.changedByUserName
					}),
					getCol({
						text: SDBP.i18n.text.GEANDERT_AM,
						tooltip: SDBP.i18n.text.GEANDERT_AM,
						filter: {
							xtype: 'bcFilterDateField',
							format: BC.utils.DateUtils.formats.DATE_ONLY
						},
						metadata: m.changedAt
					})
				]
			}
		}
	],
	getPromoteActionDetailConfig: function () {
		return { xtype: 'sdbpPromoteActionDetailTab' };
	}
});