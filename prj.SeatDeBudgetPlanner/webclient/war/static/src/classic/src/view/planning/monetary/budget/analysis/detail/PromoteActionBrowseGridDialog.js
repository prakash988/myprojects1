/**
 * Folder Action BrowseGrid
 *
 * @author Vivek.gn
 * @since 02-05-2021
 */
Ext.define('SDBP.view.planning.monetary.budget.analysis.detail.PromoteActionBrowseGridDialog', {
    extend: 'BC.component.DialogWindow',
	alias: 'widget.sdbpPromoteActionBrowseGridDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.PrimitiveValueCombobox',
		'BC.component.grid.BrowseGridPanel',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.utils.NumberUtils',
		'Ext.grid.column.Check',
		'Ext.layout.container.Fit',
		'Ext.toolbar.Fill',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.PromoteActionItemOTOModel'
	],

	listeners: {
		show: 'onPromoteActionBrowseGridDialogShow'
	},

	width: 1200,

	height: 500,

	resizable: true,

	title: SDBP.i18n.text.AUSWAHL_FORDERAKTION,

	layout: 'fit',

	// padding: 0,

	modal: true,

	bbar: [
		'->',
		BC.component.Button.createButtonSave({
			handler: 'onPromoteActionDialogSave',
			formBind: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly

		}),

		BC.component.Button.createButtonClose({
			handler: 'onPromoteActionDialogClose',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		})
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				gridConfig: '{gridConfigCode}',
				store: '{promoteActionDialogGridStore}',
				selection: '{selectedRecord}'
			},
			exportConfig: null,
			flex: 1,
			columns: function () {
				const meta = SDBP.modelGen.planning.monetary.action.PromoteActionItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						xtype: 'checkcolumn',
						text: SDBP.i18n.text.AUSWAHL,
						tooltip: SDBP.i18n.text.AUSWAHL,
						metadata: meta.isSelected,
						listeners: {
							checkchange: 'onPromoteActionGridCheckChange'
						}
					}),
					getCol({
						text: SDBP.i18n.text.NAME_FORDERAKTION,
						tooltip: SDBP.i18n.text.DER_NAME_UNTER_DEM_DER_ANWENDER_DAS_BUDGET_GESPEICHERT_HAT,
						metadata: meta.promoteActionName,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.CODE_FORDERAKTION,
						tooltip: SDBP.i18n.text.DIE_MARKE_DER_DAS_BUDGET_ZUGEORDNET_WIRD,
						metadata: meta.promoteActionCode,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.PLANUNGSJAHR,
						tooltip: SDBP.i18n.text.DAS_JAHR__FUR_DAS_DIE_ZU_ANALYSIERENDEN_FORDERAKTIONEN_DEFINIERT_WURDEN,
						metadata: meta.year,
						format: BC.utils.NumberUtils.formats.NONE,
						filter: {
							xtype: 'bcPrimitiveValueCombobox',
							bind: {
								store: '{dialogPlanningYearListStore}'
							},
							addEmptyValue: true,
							getSubmitValue: function () {
								if (this.getValue()) {
									return parseInt(this.getValue());
								}
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.TYP_FORDERUNG2,
						tooltip: SDBP.i18n.text.DER_TYP_DER_FORDERAKTION__NACH_DEM_DIE_ABRECHNUNG_ERFOLGT,
						metadata: meta.promoteActionTypeGroupName,
						cellTooltip: true,
						filter: {
							xtype: 'bcPrimitiveValueCombobox',
							bind: {
								store: '{dialogPromoteActionTypeGroupNameStore}'
							},
							addEmptyValue: true
						}
					}),
					getCol({
						text: SDBP.i18n.text.DETAILTYP_FORDERUNG,
						tooltip: SDBP.i18n.text.DER_DETAILTYP_DER_FORDERAKTION__NACH_DEM_DIE_ABRECHNUNG_ERFOLGT,
						cellTooltip: true,
						metadata: meta.promoteActionTypeName,
						filter: {
							xtype: 'bcPrimitiveValueCombobox',
							bind: {
								store: '{dialogPromoteActionTypeNameStore}'
							},
							addEmptyValue: true
						}
					}),
					getCol({
						text: SDBP.i18n.text.BASIS_VOLUMENPLANUNG,
						tooltip: SDBP.i18n.text.DIE_VOLUMENPLANUNG__DIE_DER_FORDERAKTION_ZUGRUNDE_LIEGT,
						metadata: meta.dataSourceType,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.VERKAUFSART,
						tooltip: SDBP.i18n.text.DIE_VERKAUFSART__NACH_DER_DIE_FORDERAKTION_ABGEWICKELT_WIRD,
						metadata: meta.salesType,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.planning.monetary.budget.analysis.detail.PromoteActionBrowseGridDialog.column.CUSTOMERCATEGORYSTRUCTURE,
						tooltip: SDBP.i18n.text.planning.monetary.budget.analysis.detail.PromoteActionBrowseGridDialog.tooltip.CUSTOMERCATEGORYSTRUCTURE,
						metadata: meta.customerCategoryStructureName,
						cellTooltip: true
					})
				]
			}
		}
    ]
});
