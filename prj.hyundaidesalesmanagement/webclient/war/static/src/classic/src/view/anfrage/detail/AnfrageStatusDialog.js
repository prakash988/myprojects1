/**
 * Kulanz status dialog view
 *
 * @author roman.klimes
 * @since 02.11.2017
 */
Ext.define('HDSM.view.anfrage.detail.AnfrageStatusDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.hdsmAnfrageStatusDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.i18n',
		'Ext.layout.container.Fit',
		'Ext.layout.container.VBox'

	],

	uses: [
		'HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel',
		'HDSM.modelGen.anfrage.AnfrageStatusInfoOTOModel',
		'HDSM.modelGen.anfrage.AnfrageStatusInfoOTOModel'
	],

	layout: 'fit',
	modal: true,
	constrain: true,
	closable: true,
	closeAction: 'hide',
	modeHolder: true,
	bind: {
		mode: '{statusDialogMode}'
	},
	width: 600,
	title: BC.i18n.Localizator.createKey("HDSM.i18n", "$$kulanz.dlg|Statusdialog##"),

	items: [{
		xtype: 'bcFormPanel',
		bindToRecord: 'dataStatus',
		markEditableFields: true,
		layout: 'vbox',

		items: [{
			xtype: 'bcKeyValueCombo',
			defaultBindProperty: 'selection',
			width: 270,
			queryCaching: false,
			forceSelection: true,
			editable: false,
			fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$common.field|Status##"),
			metadata: HDSM.modelGen.anfrage.AnfrageStatusInfoOTOModel.metadata.status,
			bind: {
				store: '{statusComboStore}',
				modeBehavior: '{statusFieldModeBehavior}'
			},
			listeners: {
				change: 'onStatusChange'
			}
		}, {
			xtype: 'bcKeyValueCombo',
			defaultBindProperty: 'selection',
			width: 270,
			queryCaching: false,
			forceSelection: true,
			editable: false,
			fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$common.field.zustaendig||Zuständig##"),
			metadata: HDSM.modelGen.anfrage.AnfrageStatusInfoOTOModel.metadata.zustaendig,
			bind: {
				store: '{zustaendigComboStore}',
				modeBehavior: '{zustaendigFieldModeBehavior}'
			}
		}, {
			xtype: 'bcKeyValueCombo',
			width: 270,
			queryCaching: false,
			forceSelection: true,
			editable: false,
			fieldLabel: BC.i18n.text.common.field.worker.LABEL,
			defaultBindProperty: null,
			bind: {
				selection: '{dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.bearbeiter.name + '}',
				store: '{bearbeiterComboStore}',
				//modeBehavior: '{bearbeiterHiddenModeBehavior}'
			}
		},
			// 	{
			// 	xtype: 'component',
			// 	html: BC.i18n.Localizator.createKey("HDSM.i18n", "$$BESTANDSUMSETZUNG_UMGESETZT_ERLEDIGT_INFO||Abweichungen des verkaufenden Händlers (Match) mit der Umsetzung freigeben.##"),
			// 	hidden: true,
			// 	margin: '20 0 10 0',
			// 	width: '100%',
			// 	bind: {
			// 		// visible: '{istAbweichungenDesVerkaufendenTextAvailable}'
			// 		permissionLevel: `{dataStatus.${HDSM.modelGen.anfrage.AnfrageStatusInfoOTOModel.metadata.istAbweichungenDesVerkaufendenTextAvailablePermission.name}}`
			// 	}
			// },
			// 	{
			// 	xtype: 'fieldcontainer',
			// 	hidden: true,
			// 	width: '100%',
			// 	bind: {
			// 		//hidden: '{istAnfrageKannAbweichungenModeBehavior}'
			// 		permissionLevel: `{dataStatus.${HDSM.modelGen.anfrage.AnfrageStatusInfoOTOModel.metadata.istAnfrageKannAbweichungenAvailablePermission.name}}`
			// 	},
			// 	items: [{
			// 		xtype: 'checkboxfield',
			// 		margin: '20 0 10 0',
			// 		boxLabel: SDP.i18n.text.kulanzBrowseTab.multiandernStatusDialog.field.istAnfrageKannAbweichungen.TITLE,
			// 		bind: {
			// 			value: '{istAnfrageKannAbweichungen}',
			// 		},
			// 		listeners: {
			// 			change: 'onIstAnfrageKannAbweichungenCheckbox'
			// 		}
			// 	}]
			// }
			// 	{
			// 	xtype: 'sdpAnfrageCarListContainer',
			// 	width: 550,
			// 	margin: '20 0 0 0',
			// 	bind: {
			// 		data: '{anfrageFahrzeuglisteErgebnisListData}',
			// 		modeBehavior: `{istAbweichungenDesVerkaufendenTextModeBehaviorWithCheckBoxModeBehavior}`
			// 	},
			// 	listeners: {
			// 		download: 'onCarListDownload'
			// 	}
			// }
		],
		buttons: [
			BC.component.Button.createButtonOk({
				modeBehavior: null,
				handler: 'onStatusDialogOk'
			}),
			BC.component.Button.createButtonCancel({
				modeBehavior: null,
				handler: 'onStatusDialogCancel'
			})]
	}]
});