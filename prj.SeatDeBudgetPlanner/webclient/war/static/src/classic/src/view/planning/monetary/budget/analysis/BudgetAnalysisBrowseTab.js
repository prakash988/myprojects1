/**
 * Budget Analysis Browse Tab
 *
 * @author Vivek.gn
 * @since 07-04-2021
 */
Ext.define('SDBP.view.planning.monetary.budget.analysis.BudgetAnalysisBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpBudgetAnalysisBrowseTab',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.FilterLocalizedEnumCombo',
		'BC.modelGen.KeyValueOTOModel',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'BC.utils.DateUtils',
		'BC.utils.NumberUtils',
		'Ext.toolbar.Fill',
		'SDBP.EnumMetadata',
		'SDBP.i18n',
		'SDBP.modelGen.budget.analysis.BudgetAnalysisBrowseViewOTOModel',
		'SDBP.modelGen.budget.analysis.BudgetAnalysisItemOTOModel',
		'SDBP.view.planning.monetary.budget.analysis.BudgetAnalysisBrowseTabController',
		'SDBP.view.planning.monetary.budget.analysis.BudgetAnalysisBrowseTabViewModel'
	],


	title: SDBP.i18n.text.ANALYSEN,

	viewModel: { type: 'sdbpBudgetAnalysisBrowseTabViewModel' },
	controller: /*  */ 'sdbpBudgetAnalysisBrowseTabController',

	bbar: [
		'->',
		BC.component.Button.createButtonNew({
			handler: 'onBtnNew',
			bind: {
				permissionLevel: '{budgetAnalysisCreationPermissionLevel}'
			}
		}),

		BC.component.Button.createButtonCopy({
			handler: 'onBtnCopy',
			disabled: true,
			bind: {
				behavior: '{behaviorBtnCopy}'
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
				gridConfig: '{gridConfigCode}'
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onBtnDetail',
			},
			exportConfig: {
				permissionFieldName: SDBP.modelGen.budget.analysis.BudgetAnalysisBrowseViewOTOModel.metadata.budgetAnalysisExportListPermissionLevel.name
			},
			columns: function () {
				const meta = SDBP.modelGen.budget.analysis.BudgetAnalysisItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: SDBP.i18n.text.MARKE,
						tooltip: SDBP.i18n.text.DIE_MARKE_DER_DIE_ANALYSE_ZUGEORDNET_IST,
						metadata: meta.carBrand,
						filter: {
							xtype: 'bcKeyValueCombo',
							store: {
								type: 'bcKeyValueStore',
								url: 'budget/getAvailableCarBrandListAnalysis.json',
								addEmptyValue: true
							}
						}
					}),
					getCol({
						text: SDBP.i18n.text.PLANUNGSJAHR,
						tooltip: SDBP.i18n.text.DAS_JAHR__FUR_DAS_DIE_ANALYSIERTEN_AKTIONEN_DEFINIERT_WURDEN,
						metadata: meta.year,
						format: BC.utils.NumberUtils.formats.NONE,
						filter: {
							xtype: 'bcKeyValueCombo',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							valueField: BC.modelGen.KeyValueOTOModel.metadata.text.name,
							store: {
								type: 'bcKeyValueStore',
								url: 'budget/getAvailablePlanningYearList.json',
								addEmptyValue: true
							}
						}
					}),
					getCol({
						text: SDBP.i18n.text.TYP_DER_ANALYSE,
						tooltip: SDBP.i18n.text.TYP_DER_ANALYSE,
						metadata: meta.budgetAnalysisType,
						filter: {
							xtype: 'bcFilterLocalizedEnumCombo',
							enumName: SDBP.EnumMetadata.budget.BudgetAnalysisType.systemName,
							addEmptyValue: true
						}
					}),
					getCol({
						text: SDBP.i18n.text.NAME,
						tooltip: SDBP.i18n.text.DER_NAME_UNTER_DEM_DER_ANWENDER_DIE_ANALYSE_GESPEICHERT_HAT,
						metadata: meta.budgetAnalysisName
					}),
					getCol({
						text: SDBP.i18n.text.ERSTELLER,
						tooltip: SDBP.i18n.text.DER_BENUTZER__DER_DEN_BUDGETRAHMEN_ERSTELLT_HAT,
						metadata: meta.createdByUserName
					}),
					getCol({
						text: SDBP.i18n.text.SICHTBARKEIT,
						tooltip: SDBP.i18n.text.DIE_DEFINIERT_OB_DIE_ANALYSE_FUR_ANDERE_BENUTZER_SICHTBAR_UND_EINSEHBAR_IST,
						metadata: meta.visibilityType,
						filter: {
							xtype: 'bcFilterLocalizedEnumCombo',
							enumName: SDBP.EnumMetadata.budget.BudgetAnalysisVisibilityType.systemName,
							addEmptyValue: true
						}
					}),
					getCol({
						text: SDBP.i18n.text.VON1,
						tooltip: SDBP.i18n.text.DAS_DATUM_AB_DEM_DIE_AUSGEWAHLTEN_FORDERAKTIONEN_ANALYSIERT_WERDEN,
						metadata: meta.validSince,
						format: BC.utils.DateUtils.formats.MONTH_AND_YEAR
					}),
					getCol({
						text: SDBP.i18n.text.BIS1,
						tooltip: SDBP.i18n.text.DAS_DATUM_BIS_ZU_DEM_DIE_AUSGEWAHLTEN_FORDERAKTIONEN_ANALYSIERT_WERDEN,
						metadata: meta.validUntil,
						format: BC.utils.DateUtils.formats.MONTH_AND_YEAR
					})
				]
			}
		}
	]
});
