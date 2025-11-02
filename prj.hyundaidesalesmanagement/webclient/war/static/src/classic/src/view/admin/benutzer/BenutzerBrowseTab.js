/**
 * Benutzer browse tab
 *
 * @author Vladislav Kostka
 * @since 14.01.2019
 */
Ext.define('HDSM.view.admin.benutzer.BenutzerBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmBenutzerBrowseTab',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'Ext.toolbar.Separator',
		'HDSM.IconClassMap',
		'HDSM.i18n',
		'HDSM.modelGen.admin.BenutzerBrowseViewItemOTOModel',
		'HDSM.modelGen.admin.BenutzerBrowseViewOTOModel',
		'HDSM.view.admin.benutzer.BenutzerDetailTab'
	],

	uses: [
		'HDSM.view.admin.benutzer.BenutzerBrowseTabController',
		'HDSM.view.admin.benutzer.BenutzerBrowseTabViewModel'
	],

	viewModel: { type: 'hdsmBenutzerBrowseTabViewModel' },
	controller: 'hdsmBenutzerBrowseTabController',

	listeners: {
		render: 'onRender'
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	title: HDSM.i18n.text.admin.menu.label.BENUTZER,

	config: {
		detailTabConfig: { xtype: 'hdsmBenutzerDetailTab' }
	},

	bbar: [
		'->',
		BC.component.Button.createButtonDetail({
			handler: 'onBtnDetail',
			disabled: true,
			modeBehavior: undefined,
			bind: {
				disabled: '{!editButtonBehavior.disabled}'
			}
		}),
		'-'
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{benutzerGridStore}',
				selection: '{selectedBenutzerRecord}',
				gridConfig: '{gridConfigCode}'
			},
			exportConfig: {
				permissionFieldName: HDSM.modelGen.admin.BenutzerBrowseViewOTOModel.metadata.benutzerListExportPermissionLevel.name
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onBtnDetail'
			},
			columns: function () {
				const metaData = HDSM.modelGen.admin.BenutzerBrowseViewItemOTOModel.metadata;
				const getCol = BC.utils.ClassicGridUtils.getColumnByType;
				return [
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.GUID,
						tooltip: HDSM.i18n.text.text.admin.field.label.EINDEUTIGE_ID_DES_BENUTZERS,
						metadata: metaData.ssoBenutzerIdent
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.BENUTZER_NAME,
						tooltip: HDSM.i18n.text.text.admin.field.label.BENUTZER_NAME,
						metadata: metaData.ssoBenutzerName,
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.ERSTELLUNGSDATUM_HMD,
						tooltip: HDSM.i18n.text.text.admin.field.label.ERSTELLUNGSDATUM_HMD,
						metadata: metaData.ssoErstellungDatum
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.AENDERUNGSDATUM,
						tooltip: HDSM.i18n.text.text.admin.field.label.AENDERUNGSDATUM,
						metadata: metaData.ssoAenderungDatum
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.HDL_NR,
						tooltip: HDSM.i18n.text.text.admin.field.label.HAENDLERNUMMER_DER_BENUTZER_ZUGEORDNET_IST,
						metadata: metaData.haendlerNummer
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.HDL_ART,
						tooltip: HDSM.i18n.text.text.admin.field.label.HAENDLERART,
						metadata: metaData.haendlerArtBezeichnung,
						filter: {
							xtype: 'bcKeyValueCombo',
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name,
							//operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							bind: {
								store: '{dealersStore}'
							},
							listConfig: {
								minWidth: 240
							},
							listeners: {
								select: (combo) => {
									// select event is called only when item is selected
									combo.operator = BC.EnumMetadata.comparisonOperator.constants.EQUALS.name;
								},
								change: (combo) => {
									// change event is called on text change and before item is selected (select event)
									// Hence in case when item is selected, the select event handler will override combo.operator
									combo.operator = BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name;
								}
							},
							getSubmitValue: function () {
								return this.getRawValue();
							}
						}
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.HDL_AKTIV,
						tooltip: HDSM.i18n.text.text.admin.field.label.HAENDLER_AKTIV_JA_NEIN,
						metadata: metaData.haendlerAktiv,
						iconMapper: HDSM.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: HDSM.IconClassMap,
							addEmptyValue: true
						}
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.HDL_NAME,
						tooltip: HDSM.i18n.text.text.admin.field.label.HAENDLERNAME,
						metadata: metaData.haendlerName
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.HDL_ORT,
						tooltip: HDSM.i18n.text.text.admin.field.label.ORT_DES_HAENDLERS,
						metadata: metaData.haendlerOrt
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.HAUPT_HDL_NR,
						tooltip: HDSM.i18n.text.text.admin.field.label.HAENDLERNUMMER_DES_HAUPTHAENDLERS,
						metadata: metaData.hauptHaendlerNummer
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.HAUPT_HDL_NAME,
						tooltip: HDSM.i18n.text.text.admin.field.label.NAME_DES_HAUPTHAENDLERS,
						metadata: metaData.hauptHaendlerName
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.FUNKTION,
						tooltip: HDSM.i18n.text.text.admin.field.label.CODE_DER_FUNKTION,
						metadata: metaData.funktionCode
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.FUNKTION_BEZ,
						tooltip: HDSM.i18n.text.text.admin.field.label.FUNKTIONSBEZEICHNUNG,
						metadata: metaData.funktionBezeichnung
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.NACHNAME,
						tooltip: HDSM.i18n.text.text.admin.field.label.NACHNAME,
						metadata: metaData.nachname
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.VORNAME,
						tooltip: HDSM.i18n.text.text.admin.field.label.VORNAME,
						metadata: metaData.vorname
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.EMAIL,
						tooltip: HDSM.i18n.text.text.admin.field.label.EMAIL,
						metadata: metaData.email
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.TELEFON,
						tooltip: HDSM.i18n.text.text.admin.field.label.TELEFON,
						metadata: metaData.phone
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.ROLLEN_HMD,
						tooltip: HDSM.i18n.text.text.admin.field.label.ROLLEN_HMD,
						metadata: metaData.ssoBenutzerRollen,
						sortable: false
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.ROLLEN_SMS,
						tooltip: HDSM.i18n.text.text.admin.field.label.ROLLEN_IM_SALES_MANAGEMENT_SYSTEM,
						metadata: metaData.benutzerRollen,
						sortable: false
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.REGIONEN,
						tooltip: HDSM.i18n.text.text.admin.field.label.ZUSTAENDIG_FUER_REGION,
						metadata: metaData.regionList,
						sortable: false
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.DISTRIKTE,
						tooltip: HDSM.i18n.text.text.admin.field.label.ZUSTAENDIG_FUER_DISTRIKT,
						metadata: metaData.distriktList,
						sortable: false
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.ANGELEGT_AM,
						tooltip: HDSM.i18n.text.text.admin.field.label.ANGELEGT_AM_SMALL,
						metadata: metaData.angelegtAm
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.GEAENDERT_AM,
						tooltip: HDSM.i18n.text.text.admin.field.label.GEAENDERT_AM_SMALL,
						metadata: metaData.geaendertAm
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.GEAENDERT_DURCH,
						tooltip: HDSM.i18n.text.text.admin.field.label.GEAENDERT_DURCH_SMALL,
						metadata: metaData.changedByUserName
					}),
					getCol({
						text: HDSM.i18n.text.text.admin.field.label.LETZTER_LOGIN,
						tooltip: HDSM.i18n.text.text.admin.field.label.DATUM_DER_LETZTEN_ANMELDUNG,
						metadata: metaData.letzterLogin
					})
				]
			}
		}
	]
});
