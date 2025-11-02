/**
 * Anfrage detail - Historie subtab view
 *
 * @author roman.klimes
 * @since 02.08.2016
 */
Ext.define('HDSM.view.anfrage.detail.historie.AnfrageHistorieSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.hdsmAnfrageHistorieSubTab',

	requires: [
		'BC.component.grid.GridPanel',
		'HDSM.i18n',
		'HDSM.view.anfrage.detail.historie.AnfrageHistorieSubTabController',
		'HDSM.view.anfrage.detail.historie.AnfrageHistorieSubTabViewModel'
	],

	viewModel: {
		type: 'hdsmAnfrageHistorieSubTabViewModel'
	},
	controller: 'hdsmAnfrageHistorieSubTabController',

	layout: 'fit',
	title: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.historie.AnfrageHistorieSubTab|Historie##"),

	items: [{
		xtype: 'bcGridPanel',
		bind: {
			store: '{historyStore}'
		},

		columns: function () {
			return HDSM.view.anfrage.detail.historie.AnfrageHistorieSubTab.getColumns();
		}
	}]
});

//grid columns
HDSM.view.anfrage.detail.historie.AnfrageHistorieSubTab.getColumns = function () {
	const itemOTO = HDSM.modelGen.anfrage.AnfrageHistorieItemOTOModel.metadata,
		getCol = BC.utils.ClassicGridUtils.getColumnByType;

	return [{
		xtype: 'bcRowNumbererColumn'
	},
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.historie.AnfrageHistorieSubTab|Anfrage-typ##"),
			metadata: itemOTO.typBezeichnung,
			cellTooltip: true,
			width: 150
		}),
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.historie.AnfrageHistorieSubTab|Anlass##"),
			metadata: itemOTO.anlassBezeichnung,
			cellTooltip: true,
			width: 200
		}),
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.historie.AnfrageHistorieSubTab|Status##"),
			metadata: itemOTO.status,
			cellTooltip: true,
			width: 130
		}),
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.historie.AnfrageHistorieSubTab|Zuständig##"),
			metadata: itemOTO.zustandigBenutzerGrpName,
			cellTooltip: true,
			width: 100
		}),
		getCol({
			text: BC.i18n.text.common.field.worker.LABEL,
			metadata: itemOTO.vkfBearbeiter,
			cellTooltip: true,
			width: 140
		}),
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.historie.AnfrageHistorieSubTab|Offene Freigabe(n)##"),
			metadata: itemOTO.offeneFreigabe,
			cellTooltip: true,
			width: 100
		}),
		getCol({
			text: BC.i18n.text.common.grid.col.changedBy.TITLE,
			metadata: itemOTO.userName,
			tooltip: BC.i18n.text.common.tip.col.changedBy.TEXT,
			cellTooltip: true,
			width: 145
		}),
		getCol({
			text: BC.i18n.text.common.grid.col.geaendertAm.TITLE,
			metadata: itemOTO.createDate,
			width: 160,
			format: BC.utils.DateUtils.formats.DATE_TIME,
			tooltip: BC.i18n.text.common.tip.geaendertAm.TEXT,
			cellTooltip: true
		}),
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.historie.AnfrageHistorieSubTab|Lösung##"),
			metadata: itemOTO.loesung,
			cellTooltip: true,
			width: 150
		})
	]
};