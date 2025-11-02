/**
 * Benutzer detail dialog
 *
 * @author Ladislav Solana
 * @since 14.01.2019
 */
Ext.define('HDSM.view.admin.benutzer.BenutzerDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.hdsmBenutzerDetailDialog',

	requires: [
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'BC.component.form.CheckBox',
		'BC.component.multiselector.MultiSelector',
		'BC.component.form.TextField',
		'BC.component.Button',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.modelGen.KeyValueOTOModel',
		'HDSM.i18n',
		'HDSM.modelGen.admin.BenutzerDetailOTOModel',
		'HDSM.modelGen.admin.DistriktOTOModel',
		'HDSM.modelGen.admin.RegionOTOModel',
		'HDSM.view.admin.benutzer.BenutzerDetailDialogController',
		'HDSM.view.admin.benutzer.BenutzerDetailDialogViewModel',
		'HDSM.component.Button'
	],

	viewModel: {
		type: 'hdsmBenutzerDetailDialogViewModel'
	},

	controller: 'hdsmBenutzerDetailDialogController',

	autoHeight:true,
	closable: false,
	layout: 'fit',
	modal: true,
	width: 1024,
	maxHeight: 768,
	modeHolder: true,
	bind: {
		mode: '{newsDialogMode}',
	},

	title: HDSM.i18n.text.admin.benutzer.title.BENUTZER_DETAILS,
	form: {
		xtype: 'bcFormPanel',
		margin: 0,
		padding: 0,
		autoScroll: true,
		bindToRecord: 'benutzerDetailRecord',
		markEditableFields: true,
		trackResetOnLoad: true,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bbar: [
			'->',
			HDSM.component.Button.createButtonEdit({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				handler: 'onEdit',
				bind: {
					behavior: '{benutzerModificationBehavior}'
				}
			}),
			HDSM.component.Button.createButtonSave({
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				handler: 'onSave'
			}),
			HDSM.component.Button.createButtonClose({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				handler: 'onCancel'
			}),
			HDSM.component.Button.createButtonCancel({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				handler: 'onCancel'
			}),
		],

		fieldDefaults: {
			labelWidth: 145,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
			bindOn: 'both'
		},

		items: [
			{
				xtype: 'container',
				layout: {
					type: 'hbox'
				},
				items: [
					{
						xtype: 'fieldset',
						margin: '5 5 0 0',
						flex: 1,
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						defaults: {
							labelWidth: 145,
							style: 'text-overflow: ellipsis; overflow: hidden;',
							tooltip: true
						},
						items: [
							{
								xtype: 'bcTextField',
								fieldLabel: HDSM.i18n.text.text.common.field.label.GUID,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.ssoBenutzerIdent,
								flex: 1
							},
							{
								xtype: 'bcTextField',
								fieldLabel: HDSM.i18n.text.text.common.field.label.BENUTZER_NAME,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.ssoBenutzerName,
								flex: 1
							},
							{
								xtype: 'bcTextField',
								fieldLabel: HDSM.i18n.text.text.common.field.label.NACHNAME,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.nachname,
								flex: 1
							},
							{
								xtype: 'bcTextField',
								fieldLabel: HDSM.i18n.text.text.common.field.label.VORNAME,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.vorname,
								flex: 1
							},
							{
								xtype: 'bcTextField',
								fieldLabel: HDSM.i18n.text.text.common.field.label.ROLLE_HMD,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.ssoBenutzerRolle,
								flex: 1
							},
							{
								xtype: 'bcTextField',
								fieldLabel: HDSM.i18n.text.text.common.field.label.FUNKTION,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.funktionCode,
								flex: 1
							},
							{
								xtype: 'bcTextField',
								fieldLabel: HDSM.i18n.text.text.common.field.label.FUNKTION_BEZEICHNUNG,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.funktionBezeichnung,
								flex: 1
							},
							{
								xtype: 'bcTextField',
								fieldLabel: HDSM.i18n.text.text.common.field.label.EMAIL,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.email,
								vtype: 'email',
								flex: 1
							},
							{
								xtype: 'bcTextField',
								fieldLabel: HDSM.i18n.text.text.common.field.label.TELEFON,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.phone,
								flex: 1
							},
						],

					},
					{
						xtype: 'fieldset',
						margin: '5 5 0 5',
						flex: 1,
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						defaults: {
							labelWidth: 145,
							style: 'text-overflow: ellipsis; overflow: hidden;',
							tooltip: true
						},
						items: [
							{
								xtype: 'bcTextField',
								fieldLabel: HDSM.i18n.text.text.common.field.label.HAENDLER_NUMMER,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.haendlerNummer,
								flex: 1
							},
							{
								xtype: 'bcTextField',
								fieldLabel: HDSM.i18n.text.text.common.field.label.HAENDLER_ART,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.haendlerArt,
								flex: 1
							},
							{
								xtype: 'bcCheckBox',
								fieldLabel: HDSM.i18n.text.text.common.field.label.HAENDLER_AKTIV,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.istHaendlerAktiv,
							},
							{
								xtype: 'bcTextField',
								fieldLabel: HDSM.i18n.text.text.common.field.label.HAENDLER_NAME,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.haendlerName,
								flex: 1
							},
							{
								xtype: 'bcTextField',
								fieldLabel: HDSM.i18n.text.text.common.field.label.HAENDLER_ORT,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.haendlerOrt,
								flex: 1
							},
							{
								xtype: 'bcTextField',
								fieldLabel: HDSM.i18n.text.text.common.field.label.HAUPT_HAENDLER_NUMMER,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.hauptHaendlerNummer,
								flex: 1
							},
							{
								xtype: 'bcTextField',
								fieldLabel: HDSM.i18n.text.text.common.field.label.HAUPT_HAENDLER_NAME,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.hauptHaendlerName,
								flex: 1
							},
						]
					},
					{
						xtype: 'fieldset',
						margin: '5 0 0 5',
						flex: 1,
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						defaults: {
							labelWidth: 145,
							style: 'text-overflow: ellipsis; overflow: hidden;',
							tooltip: true
						},
						items: [
							{
								xtype: 'bcTextField',
								fieldLabel: HDSM.i18n.text.text.common.field.label.HAENDLER_ERSTELLUNGDDATUM,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.ssoBenutzerErstellungDatum,
								flex: 1
							},
							{
								xtype: 'bcTextField',
								fieldLabel: HDSM.i18n.text.text.common.field.label.HAENDLER_AENDERUNGSDATUM,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.ssoBenutzerAenderungDatum,
								flex: 1
							},
							{
								xtype: 'bcTextField',
								fieldLabel: HDSM.i18n.text.text.common.field.label.ANGELEGT_AM,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.angelegtAm,
								flex: 1
							},
							{
								xtype: 'bcTextField',
								fieldLabel: HDSM.i18n.text.text.common.field.label.GEAENDERT_AM,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.geaendertAm,
								flex: 1
							},
							{
								xtype: 'bcTextField',
								fieldLabel: HDSM.i18n.text.text.common.field.label.GEAENDERT_DURCH,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.changedByUserName,
								flex: 1
							},
							{
								xtype: 'bcTextField',
								fieldLabel: HDSM.i18n.text.text.common.field.label.LETZTER_LOGIN,
								metadata: HDSM.modelGen.admin.BenutzerDetailOTOModel.metadata.letzterLogin,
								flex: 1
							},
						]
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
						xtype: 'fieldset',
						title: HDSM.i18n.text.text.common.field.label.ROLLEN,
						margin: '5 5 0 0',
						flex: 1,
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						defaults: {
							style: 'text-overflow: ellipsis; overflow: hidden;',
							tooltip: true,
							labelWidth: 145
						},
						items: [
							{
								xtype: 'bcMultiSelector',
								height: 220,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
								selectToolConfig: BC.component.Button.createButtonChoose({
									handler: function () {
										this.lookupController().onShowSelectList(this, 'rollen');
									},
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly,
								}),
								search: {
									field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
										bind: {
										store: '{rollenComboStore}'
									}
								},
								bind: {
									store: '{rollenGridStore}'
								},
								columns: [
									BC.utils.ClassicGridUtils.getColumnByType({
										text: HDSM.i18n.text.text.common.field.label.NAME,
										metadata: BC.modelGen.KeyValueOTOModel.metadata.text,
										flex: 1
									})
								]
							}
						]
					},
					{
						xtype: 'fieldset',
						margin: '5 5 0 5',
						flex: 1,
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						title: HDSM.i18n.text.text.common.field.label.DISTRIKTE,
						defaults: {
							labelWidth: 145,
							style: 'text-overflow: ellipsis; overflow: hidden;',
							tooltip: true,
						},
						items: [
							{
								xtype: 'bcMultiSelector',
								height: 220,
								fieldName: 'idDistrikt',
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
								selectToolConfig: BC.component.Button.createButtonChoose({
									bind: {
										modeBehavior: '{distrikteModeBehavior}'
									},
									handler: function () {
										this.lookupController().onShowSelectList(this, 'distrikte');
									},
								}),
								search: {
									field: HDSM.modelGen.admin.DistriktOTOModel.metadata.code.name,
									bind: {
										store: '{distrikteComboStore}'
									}
								},
								bind: {
									store: '{distrikteGridStore}'
								},
								columns: [
									BC.utils.ClassicGridUtils.getColumnByType({
										text: HDSM.i18n.text.text.common.field.label.NAME,
										metadata: HDSM.modelGen.admin.DistriktOTOModel.metadata.code,
										flex: 1
									})
								]
							}
						]
					},
					{
						xtype: 'fieldset',
						margin: '5 0 0 5',
						flex: 1,
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						title: HDSM.i18n.text.text.common.field.label.REGION,
						defaults: {
							labelWidth: 145,
							style: 'text-overflow: ellipsis; overflow: hidden;',
							tooltip: true
						},
						items: [
							{
								xtype: 'bcMultiSelector',
								height: 220,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
								selectToolConfig: BC.component.Button.createButtonChoose({
									handler: function () {
										this.lookupController().onShowSelectList(this, 'regionen');
									},
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
									bind: {
										modeBehavior: '{regionenModeBehavior}'
									}
								}),
								search: {
									field: HDSM.modelGen.admin.RegionOTOModel.metadata.name.name,
									bind: {
										store: '{regionenComboStore}'
									}
								},
								bind: {
									store: '{regionenGridStore}'
								},
								columns: [
									BC.utils.ClassicGridUtils.getColumnByType({
										text: HDSM.i18n.text.text.common.field.label.NAME,
										metadata: HDSM.modelGen.admin.RegionOTOModel.metadata.name,
										flex: 1
									})
								]
							}
						]
					}

				]
			}
		]
	}
});
