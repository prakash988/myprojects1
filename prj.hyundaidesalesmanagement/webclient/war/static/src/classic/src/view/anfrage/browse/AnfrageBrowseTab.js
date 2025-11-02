/**
 * Anfrage browse tab view
 */
Ext.define('HDSM.view.anfrage.browse.AnfrageBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmAnfrageBrowseTab',

	requires: [
		'BC.i18n',
		'Ext.layout.container.VBox',
		'HDSM.view.anfrage.browse.AnfrageBrowseTabController',
		'HDSM.view.anfrage.browse.AnfrageBrowseTabViewModel',
		'HDSM.view.anfrage.detail.AnfrageWizardDialog'
	],

	uses: [
		'BC.component.grid.BrowseGridPanel',
		'Ext.toolbar.Fill',
		'HDSM.view.anfrage.detail.AnfrageDetailTab'
	],

	viewModel: {
		type: 'hdsmAnfrageBrowseTabViewModel'
	},
	controller: 'hdsmAnfrageBrowseTabController',

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	title: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab.title|Anfragen##"),


	listeners: {
		recordChange: 'onRefresh', // to refresh browse tab
		refresh: 'onRefresh'
	},

	config: {
		wizardConfig: { xtype: 'hdsmAnfrageWizardDialog' },
		detailConfig: { xtype: 'hdsmAnfrageDetailTab' }
	},

	bbar: ['->',
		BC.component.Button.createButtonNew(
			{
				handler: 'onNewAnfrage',
				// bind: {
				// 	modeBehavior: '{createModeBehavior}'
				// },
				//hidden: true
			}
		),
		BC.component.Button.createButtonDetail(
			{
				handler: 'onOpenDetail',
				modeBehavior: null,
				disabled: true,
				bind: {
					disabled: '{!selectedRecord}'
				},
				hidden: false
			}
		)
	],

	items: [{
		xtype: 'bcBrowseGridPanel',
		gridConfig: 'later',
		bind: {
			store: '{anfrageStore}',
			selection: '{selectedRecord}',
			gridConfig: '{gridConfigCode}'
		},
		columns: function () {
			return HDSM.view.anfrage.browse.AnfrageBrowseTab.getColumns();
		},
		listeners: {
			itemdblclick: 'onOpenDetail'
		}
	}]
});

//grid columns
HDSM.view.anfrage.browse.AnfrageBrowseTab.getColumns = function () {
	const itemOTO = HDSM.modelGen.anfrage.AnfrageBrowseViewItemOTOModel.metadata,
		getCol = BC.utils.ClassicGridUtils.getColumnByType;

	return [
		getCol({
			text: BC.i18n.text.common.grid.col.newText.TITLE,
			tooltip: BC.i18n.text.common.grid.col.newText.TITLE,
			metadata: itemOTO.istNeuFuerAdmin,
			iconMapper: HDSM.IconClassMap,
			iconOnly: true,
			filter: {
				xtype: 'bcBooleanCombo',
				iconMapper: HDSM.IconClassMap,
				addEmptyValue: true
			}
		}),
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Zu lesen##"),
			tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Zu lesen##"),
			metadata: itemOTO.zuLesen,
			iconMapper: HDSM.IconClassMap,
			iconOnly: true,
			filter: {
				xtype: 'bcBooleanCombo',
				iconMapper: HDSM.IconClassMap,
				addEmptyValue: true
			}
		}),
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Mit Kulanz##"),
			tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Mit Kulanz##"),
			metadata: itemOTO.istMitKulanz,
			iconMapper: HDSM.IconClassMap,
			iconOnly: true,
			filter: {
				xtype: 'bcBooleanCombo',
				iconMapper: HDSM.IconClassMap,
				addEmptyValue: true
			}
		}),
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Anfrage-Nr.##"),
			tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Anfrage-Nr.##"),
			metadata: itemOTO.anfrageNr
		}),
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Anfragetyp##"),
			tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Anfragetyp##"),
			metadata: itemOTO.anfrageTyp,
			filter: {
				xtype: 'bcComboBox',
				bind: {
					store: '{anfragetypFilterStore}'
				},
				listConfig: {
					minWidth: 130
				}
			}
		}),
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Anlass##"),
			tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Anlass##"),
			metadata: itemOTO.anlass
		}),
		getCol({
			text: HDSM.i18n.text.REGION,
			tooltip: HDSM.i18n.text.REGION,
			metadata: itemOTO.region
		}),
		getCol({
			text: HDSM.i18n.text.DISTRIKT,
			tooltip: HDSM.i18n.text.DISTRIKT,
			metadata: itemOTO.distrikt
		}),
		getCol({
			text: HDSM.i18n.text.DLV,
			tooltip: HDSM.i18n.text.DLV,
			metadata: itemOTO.dlv
		}),
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Status##"),
			tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Status##"),
			metadata: itemOTO.status,
			tdCls: 'anfrageStatus',
			renderer: function (value, metaData) {
				if (value != null) {
					metaData.tdCls += ' statusId-' + value.id;
					return value.text;
				}
			},
		}),
		getCol({
			text: BC.i18n.text.common.grid.col.haendlerName.TITLE,
			tooltip: BC.i18n.text.common.grid.col.haendlerName.TITLE,
			metadata: itemOTO.haendlerName
		}),
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Hdl##"),
			tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Hdl##"),
			metadata: itemOTO.hdlNr
		}),
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Hdl-Ort##"),
			tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Hdl-Ort##"),
			metadata: itemOTO.hdlOrt
		}),
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Zuständig##"),
			tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Zuständig##"),
			metadata: itemOTO.zustandigBenutzerGrpName,
			filter: {
				xtype: 'bcComboBox',
				operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
				bind: {
					store: '{zustaendigFilterStore}'
				},
				listConfig: {
					minWidth: 130
				}
			}
		}),
		getCol({
			text: BC.i18n.text.common.grid.col.worker.TITLE,
			tooltip: BC.i18n.text.common.grid.col.worker.TITLE,
			metadata: itemOTO.bearbeiter
		}),
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Kulanzscore##"),
			tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Kulanzscore##"),
			metadata: itemOTO.kulanzCore
		}),
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Offene Freigabe(n)##"),
			tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Offene Freigabe(n)##"),
			metadata: itemOTO.offerFreigabe
		}),
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Lesebestätigung fehlt von##"),
			tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Lesebestätigung fehlt von##"),
			metadata: itemOTO.lesebestaetigungFehltVon
		}),
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Status final##"),
			tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Status final##"),
			metadata: itemOTO.istStatusFinal,
			iconMapper: HDSM.IconClassMap,
			iconOnly: true,
			filter: {
				xtype: 'bcBooleanCombo',
				iconMapper: HDSM.IconClassMap,
				addEmptyValue: true
			}
		}),
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Erstellt Rolle##"),
			tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.browse.AnfrageBrowseTab|Erstellt Rolle##"),
			metadata: itemOTO.erstelltRolle,
			filter: {
				xtype: 'bcComboBox',
				defaultOperator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
				bind: {
					store: '{erstelltVonFilterStore}'
				},
				listConfig: {
					minWidth: 130
				}
			}
		}),
		getCol({
			text: BC.i18n.text.common.grid.col.createdBy.TITLE,
			tooltip: BC.i18n.text.common.grid.col.createdBy.TITLE,
			metadata: itemOTO.erstelltDurch
		}),
		getCol({
			text: BC.i18n.text.common.grid.col.erstelltAm.TITLE,
			tooltip: BC.i18n.text.common.grid.col.erstelltAm.TITLE,
			metadata: itemOTO.erstelltAm
		}),
		getCol({
			text: BC.i18n.text.common.grid.col.changedBy.TITLE,
			tooltip: BC.i18n.text.common.grid.col.changedBy.TITLE,
			metadata: itemOTO.geaendertDurch
		}),
		getCol({
			text: BC.i18n.text.common.grid.col.geaendertAm.TITLE,
			tooltip: BC.i18n.text.common.grid.col.geaendertAm.TITLE,
			metadata: itemOTO.geaendertAm
		}),
	];
};