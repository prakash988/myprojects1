/**
 * AnfrageAnlass browse tab view
 *
 * @author jakub.moravec
 * @since 20.07.2020
 */
Ext.define('HDSM.view.anfrageanlass.browse.AnfrageAnlassBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmAnfrageAnlassBrowseTab',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.column.BooleanIconColumn',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Fill',
		'Ext.toolbar.Separator',
		'HDSM.IconClassMap',
		'HDSM.i18n',
		'HDSM.view.anfrageanlass.browse.AnfrageAnlassBrowseTabController',
		'HDSM.view.anfrageanlass.browse.AnfrageAnlassBrowseTabViewModel'
	],

	uses: [
		'BC.EnumMetadata',
		'HDSM.component.Button',
		'HDSM.modelGen.anfrage.AnfrageAnlassBrowseViewItemOTOModel',
		'HDSM.modelGen.anfrage.AnfrageAnlassBrowseViewOTOModel',
		'HDSM.view.anfrageanlass.detail.AnfrageAnlassDetailTab'
	],

	controller: 'hdsmAnfrageAnlassBrowseTabController',
	viewModel: {
		type: 'hdsmAnfrageAnlassBrowseTabViewModel'
	},

	title: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.AnfrageAnlassBrowseTab.title|Anfrage-Anlässe##"),


	layout: 'fit',

	bodyPadding: '0 0 0 7',

	config: {
		detailTabConfig: { xtype: 'hdsmAnfrageAnlassDetailTab' }
	},

	bbar: [
		'->',
		HDSM.component.Button.createButtonDetail({
			handler: 'onOpenDetail',
			disabled: true,
			bind: {
				disabled: '{!currentRecord}'
			}
		}),
		HDSM.component.Button.createButtonNew({
			handler: 'onNew',
		}),

		HDSM.component.Button.createButtonCopy({
			handler: 'onCopy',
			disabled: true,
			bind: {
				disabled: '{!currentRecord}'
			}
		}),
		HDSM.component.Button.createButtonDelete({
			handler: 'onDelete',
			disabled: true,
			bind: {
				disabled: '{!currentRecord}'
			}
		}),
		'-'
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			plugins: [{
				ptype: 'bcCellEditingPlugin',
				clicksToEdit: 1,
				listeners: {
					beforeedit: 'onBeforeGeprueftEdit'
				}
			}],
			bind: {
				store: '{gridStore}',
				selection: '{currentRecord}',
				gridConfig: '{gridConfigCode}',
			},
			exportConfig: {
				permissionFieldName: HDSM.modelGen.anfrage.AnfrageAnlassBrowseViewOTOModel.metadata.anfrageAnlassListExportPermissionLevel.name
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onOpenDetail',
			},
			columns: function () {
				const metaData = HDSM.modelGen.anfrage.AnfrageAnlassBrowseViewItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;
				return [

					getCol({
						text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.AnfrageAnlassBrowseTab.column|Aktiv##"),
						tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.AnfrageAnlassBrowseTab.column|Aktiv##"),
						metadata: metaData.aktiv,
						iconMapper: HDSM.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: HDSM.IconClassMap,
							addEmptyValue: true
						}
					}),
					getCol({
						text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.AnfrageAnlassBrowseTab.column|Anfrage-Typ##"),
						tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.AnfrageAnlassBrowseTab.column|Anfrage-Typ##"),
						metadata: metaData.anfrageTypBezeichnung,
						filter: {
							xtype: 'bcKeyValueCombo',
							bind: {
								store: '{anfrageTypStore}'
							},
							getSubmitValue: function () {
								return this.getRawValue();
							}
						}
					}),
					getCol({
						text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.AnfrageAnlassBrowseTab.column|Anfrage-Anlass##"),
						tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.AnfrageAnlassBrowseTab.column|Anfrage-Anlass##"),
						metadata: metaData.bezeichnung
					}),
					getCol({
						text:  HDSM.i18n.text.ERSTELLT_AM,
						tooltip:  HDSM.i18n.text.ERSTELLT_AM,
						metadata: metaData.createDate
					}),
					getCol({
						text:  HDSM.i18n.text.ERSTELLT_DURCH,
						tooltip: HDSM.i18n.text.ERSTELLT_DURCH,
						metadata: metaData.createUser
					}),

					getCol({
						text:  HDSM.i18n.text.text.common.field.label.GEAENDERT_AM,
						tooltip:  HDSM.i18n.text.text.common.field.label.GEAENDERT_AM,
						metadata: metaData.datumVorbereitet
					}),
					getCol({
						text: HDSM.i18n.text.text.common.field.label.GEAENDERT_DURCH,
						tooltip: HDSM.i18n.text.text.common.field.label.GEAENDERT_DURCH,
						metadata: metaData.benutzerAlsVorbereitet
					}),
					getCol({
						//xtype: 'bcBooleanIconColumn',
						text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.AnfrageAnlassBrowseTab.column|Gepruft##"),
						tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.AnfrageAnlassBrowseTab.column|Gepruft##"),
						metadata: metaData.istGeprueft,
						iconMapper: HDSM.IconClassMap,
						iconOnly: true,
						editor: { xtype: 'bcBooleanCombo' },
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: HDSM.IconClassMap,
							addEmptyValue: true
						}
					}),

					getCol({
						text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.AnfrageAnlassBrowseTab.column|Gepruft am##"),
						tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.AnfrageAnlassBrowseTab.column|Gepruft am##"),
						metadata: metaData.datumGeprueft
					}),
					getCol({
						text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.AnfrageAnlassBrowseTab.column|Gepruft durch##"),
						tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.AnfrageAnlassBrowseTab.column|Gepruft durch##"),
						metadata: metaData.benutzerAlsGeprueftDurch
					})
				]
			}
		}
	]
});
