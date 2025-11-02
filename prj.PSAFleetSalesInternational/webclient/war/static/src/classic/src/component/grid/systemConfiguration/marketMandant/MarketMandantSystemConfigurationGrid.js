/**
 * Market Mandant System Configuration Grid
 *
 * @author mariia.myhulia
 * @since 08.11.2022
 */

Ext.define('PSAFS.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGrid', {
	extend: 'BC.component.grid.BrowseGridPanel',
	alias: 'widget.psafsMarketMandantSystemConfigurationGrid',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'BC.utils.NumberUtils',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.component.grid.filter.MandantColumnFilter',
		'PSAFS.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGridController',
		'PSAFS.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGridModel',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationBrowseViewOTOModel',
		'PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationItemOTOModel'
	],


	viewModel: { type: 'psafsMarketMandantSystemConfigurationGridModel' },
	controller: /*  */ 'psafsMarketMandantSystemConfigurationGridController',

	gridConfig: PSAFS.EnumMetadata.grid.MarketMandantSystemConfigurationGridViewType.constants.DEFAULT.name,

	bind: {
		store: '{gridStore}',
		selection: '{selectedRecord}'
	},
	exportConfig: {
		permissionFieldName: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationBrowseViewOTOModel.metadata.marketMandantSystemConfigurationListExportPermissionLevel.name,
	},

	listeners: {
		itemdblclick: 'onItemdblclick',
	},

	pagingConfig: {
		buttons: [
			PSAFS.component.Button.createButtonDetail({
				handler: 'onDetailClick',
				bind: {
					disabled: '{!selectedRecord}'
				}
			})
		],
		prependButtons: true,
	},

	columns: function () {
		const m = PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationItemOTOModel.metadata,
			getCol = BC.utils.ClassicGridUtils.getColumnByType;
		return [
			PSAFS.component.grid.ColumnFactory.marketFilterColumn(
				m.marketName,
				'systemConfiguration/readAvailableFilterMarketNameList.json'
			),
			// getCol({
			// 	text: PSAFS.i18n.text.MARKET,
			// 	metadata: m.marketName,
			// 	filter: {
			// 		xtype: 'bcKeyValueCombo',
			// 		operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
			// 		store: {
			// 			type: 'bcKeyValueStore',
			// 			url: 'systemConfiguration/readAvailableFilterMarketNameList.json',
			// 			addEmptyValue: true
			// 		}
			// 	},
			// 	cellTooltip: true
			// }),
			PSAFS.component.grid.ColumnFactory.brandFilterColumn(
				m.mandant,
				'systemConfiguration/readAvailableFilterMandantList.json'
			),
			// getCol({
			// 	text: PSAFS.i18n.text.BRAND,
			// 	metadata: m.mandant,
			// 	filter: {
			// 		xtype: 'bcMandantColumnFilter',
			// 		storeLoadUrl: 'systemConfiguration/readAvailableFilterMandantList.json'
			// 	},
			// 	cellTooltip: true
			// }),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGrid.grid.column.PROTOCOLMANAGEMENTSUPPORTED,
				metadata: m.protocolManagementSupported,
				iconOnly: true,
				filter: {
					xtype: 'bcBooleanCombo',
					iconMapper: PSAFS.IconClassMap,
					forceSelection: true,
					addEmptyValue: true
				},
				iconMapper: PSAFS.IconClassMap,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGrid.grid.column.LOCALPROTOCOLACCESSIBLEFORALLDEALERS,
				metadata: m.localProtocolAccessibleForAllDealers,
				iconOnly: true,
				filter: {
					xtype: 'bcBooleanCombo',
					iconMapper: PSAFS.IconClassMap,
					forceSelection: true,
					addEmptyValue: true
				},
				iconMapper: PSAFS.IconClassMap,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGrid.grid.column.REGULARINITEXPORTSUPPORTED,
				metadata: m.regularInitExportSupported,
				iconOnly: true,
				filter: {
					xtype: 'bcBooleanCombo',
					iconMapper: PSAFS.IconClassMap,
					forceSelection: true,
					addEmptyValue: true
				},
				iconMapper: PSAFS.IconClassMap,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGrid.grid.column.NATIONALPROTOCOLEXPORTEDASLOCAL,
				metadata: m.nationalProtocolExportedAsLocal,
				iconOnly: true,
				filter: {
					xtype: 'bcBooleanCombo',
					iconMapper: PSAFS.IconClassMap,
					forceSelection: true,
					addEmptyValue: true
				},
				iconMapper: PSAFS.IconClassMap,
				cellTooltip: true

			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGrid.grid.column.PROFITABILITYSTUDYPROGRESSDURATIONINMINUTES,
				metadata: m.profitabilityStudyProgressDurationInMinutes,
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGrid.grid.column.FINANCIALAPPROVALSUPPORTED,
				metadata: m.financialApprovalSupported,
				iconOnly: true,
				filter: {
					xtype: 'bcBooleanCombo',
					iconMapper: PSAFS.IconClassMap,
					forceSelection: true,
					addEmptyValue: true
				},
				iconMapper: PSAFS.IconClassMap,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGrid.grid.column.PROFITABILITYSTUDYMANDATORYFORFINANCIALAPPROVAL,
				metadata: m.profitabilityStudyMandatoryForFinancialApproval,
				iconOnly: true,
				filter: {
					xtype: 'bcBooleanCombo',
					iconMapper: PSAFS.IconClassMap,
					forceSelection: true,
					addEmptyValue: true
				},
				iconMapper: PSAFS.IconClassMap,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGrid.grid.column.FINANCIALAPPROVALOPINIONAUTHORIZATIONEXPIRATIONINHOURS,
				metadata: m.financialApprovalOpinionAuthorizationExpirationInHours,
				format: BC.utils.NumberUtils.formats.INTEGER,
				align: 'center',
				style: 'text-align: center;'
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGrid.grid.column.PASSENGERCARSUPPORTED,
				metadata: m.passengerCarSupported,
				iconOnly: true,
				filter: {
					xtype: 'bcBooleanCombo',
					iconMapper: PSAFS.IconClassMap,
					forceSelection: true,
					addEmptyValue: true
				},
				iconMapper: PSAFS.IconClassMap,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGrid.grid.column.COMMERCIALCARSUPPORTED,
				metadata: m.commercialCarSupported,
				iconOnly: true,
				filter: {
					xtype: 'bcBooleanCombo',
					iconMapper: PSAFS.IconClassMap,
					forceSelection: true,
					addEmptyValue: true
				},
				iconMapper: PSAFS.IconClassMap,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGrid.grid.column.SCORINGTOOLSUPPORTED,
				metadata: m.scoringToolSupported,
				iconOnly: true,
				filter: {
					xtype: 'bcBooleanCombo',
					iconMapper: PSAFS.IconClassMap,
					forceSelection: true,
					addEmptyValue: true
				},
				iconMapper: PSAFS.IconClassMap,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGrid.grid.column.SCORINGTOOLSUPPORTEDFORALLDEALERS,
				metadata: m.scoringToolSupportedForAllDealers,
				iconOnly: true,
				filter: {
					xtype: 'bcBooleanCombo',
					iconMapper: PSAFS.IconClassMap,
					forceSelection: true,
					addEmptyValue: true
				},
				iconMapper: PSAFS.IconClassMap,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGrid.grid.column.MAXAUTOMATICSOLICITATIONCARPOOLSRATIOTHRESHOLD,
				metadata: m.maxAutomaticSolicitationCarPoolsRatioThreshold,
				format: BC.utils.NumberUtils.formats.INTEGER,
				align: 'center',
				style: 'text-align: center;'
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGrid.grid.column.MAXAUTOMATICSOLICITATIONCARPOOLCARCOUNTRATIOTHRESHOLD,
				metadata: m.maxAutomaticSolicitationCarPoolCarCountRatioThreshold,
				format: BC.utils.NumberUtils.formats.INTEGER,
				align: 'center',
				style: 'text-align: center;'
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGrid.grid.column.MINAUTOMATICSOLICITATIONCARCOUNTTHRESHOLD,
				metadata: m.minAutomaticSolicitationCarCountThreshold,
				format: BC.utils.NumberUtils.formats.INTEGER,
				align: 'center',
				style: 'text-align: center;'
			}),

		]

	}
});