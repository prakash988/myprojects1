/**
 * Anfrage detail - Bezüge subtab view
 *
 * @author roman.klimes
 * @since 02.08.2016
 */
Ext.define('HDSM.view.anfrage.detail.freigabe.AnfrageFreigabeSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.hdsmAnfrageFreigabeSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.DialogWindow',
		'BC.component.FormDialogWindow',
		'BC.component.form.FormPanel',
		'BC.component.form.NumberField',
		'BC.component.form.TextField',
		'BC.component.grid.GridPanel',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'HDSM.component.form.FileUploadField',
		'HDSM.view.anfrage.detail.freigabe.AnfrageFreigabeSubTabController',
		'HDSM.view.anfrage.detail.freigabe.AnfrageFreigabeSubTabViewModel'
	],

	uses: [
		'HDSM.modelGen.anfrage.AnfrageBezugItemOTOModel'
	],

	viewModel: {
		type: 'hdsmAnfrageFreigabeSubTabViewModel'
	},
	controller: 'hdsmAnfrageFreigabeSubTabController',

	modeHolder: true,
	bind: {
		mode: '{masterTabMode}'
	},

	listeners: {
		render: 'onRefresh',
		collectdata: 'onCollectData',
		anlassChange: 'onAnlassChange'
	},

	title: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.freigabe.AnfrageFreigabeSubTab|Bezüge##"),

	scrollable: true,
	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	lazyItems: [
		{
		xtype: 'bcDialogWindow',
		width: 380,
		layout: 'fit',
		modal: true,
		constrain: true,
		modeHolder: true,
		bind: {
			title: '{bezugDialogTitle}',
			mode: '{bezugDialogMode}'
		},
		lazyConfigName: 'bezugDialog',

		items: [{
			xtype: 'bcFormPanel',
			bindToRecord: 'selectedBezugRecord',
			markEditableFields: true,
			fieldDefaults: {
				labelWidth: 90,
				width: 350,
				hidden: true,
				modeBehavior: null
			 },
			items: [
				// {
				// 	xtype: 'bcRadioGroup',
				// 	vertical: true,
				// 	hidden: false,
				// 	columns: 1,
				// 	defaults: {
				// 		defaultBindProperty: null,
				// 		hidden: true,
				// 		padding: 10
				// 	},
				// 	dataPropertyName: 'id',
				// 	metadata: HDSM.modelGen.anfrage.AnfrageBezugItemOTOModel.metadata.bezugType,
				// 	//
				// 	items: [{
				// 		boxLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$ANFRAGE.ITEM.QUALIQUALINR.LABEL||Prämienantrag##"),
				// 		inputValue: HDSM.EnumMetadata.anfrage.AnfrageBezugType.constants.PRAEMIENANTRAG.name,
				// 		bind: {
				// 			hidden: '{qualifikationRadioGroupBehavior.hidden}',
				// 			disabled: '{qualifikationRadioGroupBehavior.disabled}'
				// 		}
				// 	},
				// 		{
				// 			boxLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$ANFRAGE.ITEM.QUALIAKTION.LABEL||VFW-Haltung##"),
				// 			inputValue: HDSM.EnumMetadata.anfrage.AnfrageBezugType.constants.VFW.name,
				// 			bind: {
				// 				hidden: '{qualifikationRadioGroupBehavior.hidden}',
				// 				disabled: '{qualifikationRadioGroupBehavior.disabled}'
				// 			}
				// 		},
				// 		{
				// 			boxLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$ANFRAGE.ITEM.QUALIAKTION.LABEL||LW-Haltung##"),
				// 			inputValue: HDSM.EnumMetadata.anfrage.AnfrageBezugType.constants.LW.name,
				// 			bind: {
				// 				hidden: '{qualifikationRadioGroupBehavior.hidden}',
				// 				disabled: '{qualifikationRadioGroupBehavior.disabled}'
				// 			}
				// 		}
				// 	]
				// },
				{
					xtype: 'bcNumberField',
					fieldLabel: BC.i18n.text.common.field.year.LABEL,
					metadata: HDSM.modelGen.anfrage.AnfrageBezugItemOTOModel.metadata.jahr,
					allowBlank: false,
					bind: {
						hidden: '{carlineBehavior.hidden}',
						disabled: '{carlineBehavior.disabled}'
					}
				}, {
				// 	xtype: 'bcComboBox',
				// 	fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$COMMON.FIELD.QUARTER.LABEL||Quartal##"),
				// 	displayField: HDSM.modelGen.common.CommonString4ComboOTOModel.metadata.text.name,
				// 	valueField: HDSM.modelGen.common.CommonString4ComboOTOModel.metadata.text.name,
				// 	metadata: HDSM.modelGen.anfrage.AnfrageBezugItemOTOModel.metadata.quartal,
				// 	editable: false,
				// 	forceSelection: true,
				// 	bind: {
				// 		store: '{quarterComboStore}',
				// 		hidden: '{quarterBehavior.hidden}',
				// 		disabled: '{quarterBehavior.disabled}'
				// 	}
				//
				// }, {
					xtype: 'bcTextField',
					bindOn: 'both',
					fieldLabel: BC.i18n.text.common.common.carline.LABEL,
					metadata: HDSM.modelGen.anfrage.AnfrageBezugItemOTOModel.metadata.modellSetName,
					allowBlank: false,
					bind: {
						hidden: '{carlineBehavior.hidden}',
						disabled: '{carlineBehavior.disabled}'
					}
				}, {
				// 	xtype: 'bcNumberField',
				// 	fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$COMMON.FIELD.ANTRAGNR.LABEL||Antrags-Nr.##"),
				// 	metadata: HDSM.modelGen.anfrage.AnfrageBezugItemOTOModel.metadata.idGsVorgang,
				// 	allowBlank: false,
				// 	bind: {
				// 		hidden: '{antragNumberBehavior.hidden}',
				// 		disabled: '{antragNumberBehavior.disabled}'
				// 	}
				// }, {
				// 	xtype: 'bcComboBox',
				// 	fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$COMMON.FIELD.AKTION.LABEL||Aktion##"),
				// 	displayField: HDSM.modelGen.gsdef.GsDefShortInfoOTOModel.metadata.art.name,
				// 	valueField: HDSM.modelGen.gsdef.GsDefShortInfoOTOModel.metadata.idGsDef.name,
				// 	emptyText: HDSM.i18n.text.common.msg.searchAction.TEXT,
				// 	defaultBindProperty: 'selection',
				// 	queryParam: HDSM.modelGen.anfrage.anfrage.AnfrageBezugActionRequestITOModel.metadata.likeString.name,
				// 	minChars: 3,
				// 	allowBlank: false,
				// 	hideTrigger: true,
				// 	forceSelection: true,
				// 	metadata: HDSM.modelGen.anfrage.AnfrageBezugItemOTOModel.metadata.gsDef,
				// 	bind: {
				// 		store: '{aktionComboStore}',
				// 		hidden: '{aktionBehavior.hidden}',
				// 		disabled: '{aktionBehavior.disabled}'
				// 	}
				// }, {
					xtype: 'bcTextField',
					bindOn: 'both',
					fieldLabel: BC.i18n.text.common.field.vin.LABEL,
					metadata: HDSM.modelGen.anfrage.AnfrageBezugItemOTOModel.metadata.fgn,
					bind: {
						hidden: '{fgnBehavior.hidden}',
						disabled: '{fgnBehavior.disabled}'
					}
				}
				// , {
				// 	xtype: 'bcDisplayField',
				// 	value: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.label.oder.LABEL||oder##"),//HDSM.i18n.text.anfrage.label.oder.LABEL,
				// 	style: 'padding-top:5px; padding-bottom:5px;',
				// 	defaultBindProperty: null,
				// 	hideEmptyLabel: false,
				// 	bind: {
				// 		hidden: '{fgnKomJahrBehavior.hidden}'
				// 	}
				//  }
				 //, {
				// 	xtype: 'container',
				// 	layout: {
				// 		type: 'hbox',
				// 		align: 'left'
				// 	},
				// 	defaults: {
				// 		hidden: true
				// 	},
				// 	items: [{
				// 		xtype: 'bcTextField',
				// 		bindOn: 'both',
				// 		fieldLabel: BC.i18n.text.common.field.kom.LABEL + '/' + BC.i18n.text.common.field.year.LABEL,
				// 		metadata: HDSM.modelGen.anfrage.AnfrageBezugItemOTOModel.metadata.kommNr,
				// 		width: 180,
				// 		bind: {
				// 			hidden: '{fgnKomJahrBehavior.hidden}',
				// 			disabled: '{fgnKomJahrBehavior.disabled}'
				// 		}
				// 	}, {
				// 		xtype: 'bcNumberField',
				// 		metadata: HDSM.modelGen.anfrage.AnfrageBezugItemOTOModel.metadata.kommNrJahr,
				// 		style: 'padding-left:5px;',
				// 		hideLabel: true,
				// 		width: 55,
				// 		bind: {
				// 			hidden: '{fgnKomJahrBehavior.hidden}',
				// 			disabled: '{fgnKomJahrBehavior.disabled}'
				// 		}
				// 	}]
				// }, {
				// 	xtype: 'bcKeyValueCombo',
				// 	labelStyle: 'text-align: left;',
				// 	fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$Bestellung auswählen##"), //HDSM.i18n.text.BESTELLUNG_AUSWAHLEN,
				// 	metadata: HDSM.modelGen.anfrage.AnfrageBezugItemOTOModel.metadata.idKfz,
				// 	labelWidth: 155,
				// 	allowBlank: false,
				// 	bind: {
				// 		store: '{bestellungStore}',
				// 		hidden: '{bestellstornoBehavior.hidden}',
				// 		disabled: '{bestellstornoBehavior.disabled}'
				// 	},
				// 	minChars: 3,
				// 	hideTrigger: true,
				// 	queryParam: 'stornoLike',
				// 	emptyText: BC.i18n.Localizator.createKey("HDSM.i18n", "$$BESTELLUNG_TEXT|Erfassen Sie die KOM der Bestellung oder den Kundennamen##"), //HDSM.i18n.text.BESTELLUNG_TEXT,
				//
				// 	listConfig: {
				// 		minWidth: 300,
				// 		loadingText: BC.i18n.text.common.msg.wait.TEXT,
				// 	}
				//}
				],
			buttons: [
				BC.component.Button.createButtonOk({
					text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$ANFRAGE.BTN.OKANDNEW.TITLE||Ok und neu##"),
					//HDSM.i18n.text.anfrage.btn.okAndNew.TITLE,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForCreateOnly,
					handler: 'onBezugDialogOkAndNew',
					formBind: true
				}),
				BC.component.Button.createButtonOk({
					handler: 'onBezugDialogOk',
					formBind: true
				}),
				BC.component.Button.createButtonCancel({
					handler: 'onBezugDialogCancel'
				})]
		}]
	}, {
		xtype: 'bcFormDialogWindow',
		layout: 'fit',
		modal: true,
		constrain: true,
		closable: true,
		closeAction: 'hide',
		title: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.freigabe.AnfrageFreigabeSubTab|Import-Vorlage##"),
		//HDSM.i18n.text.IMPORT_VORLAGE,
		lazyConfigName: 'bezugImportDialog',

		form: {
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			buttons: [
				BC.component.Button.createButtonImport({
					modeBehavior: null,
					formBind: true,
					handler: 'onBezugImportDialogOk'
				}),
				BC.component.Button.createButtonCancel({
					modeBehavior: null,
					handler: 'onBezugImportDialogCancel'
				})]
		},

		items: [
			{
				xtype: 'hdsmFileUploadField',
				allowBlank: false,
				margin: '0 5 0 0',
				width: 480,
				bind: {
					value: '{uploadValue}'
				},
				listeners: {
					render: 'onFileUploadRender'
				}
			}, {
				xtype: 'button',
				text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$COMMON.BTN.HELP.LABEL||Hilfe##"),
				//HDSM.i18n.text.common.btn.help.LABEL,
				formLine: true,
				handler: 'onHelpClick'
			}]
	}],

	items: [{
		xtype: 'container',
		minHeight: 300,
		flex: 1,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		items: [{
			xtype: 'container',
			flex: 1,
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			items: [{
				xtype: 'fieldset',
				title: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.freigabe.AnfrageFreigabeSubTab|Anfrage bezieht sich auf##"),
				layout: 'fit',
				margin: 16,
				flex: 1,
				items: [{
					xtype: 'bcGridPanel',
					cls: 'bc-cell-editing',
					flex: 1,
					tbar: [
						BC.component.Button.createButtonDetail({
							handler: 'onOpenBezugDetail',
							modeBehavior: null,
							disabled: true,
							text: null,
							bind: {
								disabled: '{!selectedBezugRecord}'
							}
						}),
						BC.component.Button.createButtonNew({
							handler: 'onNewBezugDetail',
							reference: 'newBezugButton',
							modeBehavior: null,
							text: null,
							hidden: true,
							bind: {
								hidden: '{bezugNewButtonsBehavior.hidden}'
							}
						}),
						BC.component.Button.createButtonDelete({
							handler: 'onDeleteBezugDetail',
							modeBehavior: null,
							text: null,
							disabled: true,
							hidden: true,
							bind: {
								disabled: '{bezugEditDeleteButtonBehavior.disabled}',
								hidden: '{bezugEditDeleteButtonBehavior.hidden}'
							}
						}),
						BC.component.Button.createButtonEdit({
							handler: 'onEditBezugDetail',
							//iconCls: 'icon-button-detailGrid-edit',
							modeBehavior: null,
							text: null,
							disabled: true,
							hidden: true,
							bind: {
								disabled: '{bezugEditDeleteButtonBehavior.disabled}',
								hidden: '{bezugEditDeleteButtonBehavior.hidden}'
							}
						}),
						BC.component.Button.createButtonImport({
							handler: 'onBezugImport',
							hidden: true,
							bind: {
								modeBehavior: '{bezugImportButtonModeBehavior}'
							}
						}),
						// BC.component.Button.createButtonNew({
						// 	text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.freigabe.AnfrageFreigabeSubTab|Alle auswählen##"),
						// 	selected: true,
						// 	handler: 'onSelectedAll',
						// 	hidden: true,
						// 	bind: {
						// 		modeBehavior: '{auswahlButtonBehavior}'
						// 	}
						// }),
						// BC.component.Button.createButtonDelete({
						// 	text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.freigabe.AnfrageFreigabeSubTab|Auswahl aufheben##"),
						// 	selected: false,
						// 	handler: 'onDeselectedAll',
						// 	hidden: true,
						// 	bind: {
						// 		modeBehavior: '{auswahlButtonBehavior}'
						// 	}
						// }),
						BC.component.Button.createButtonCopy({
							text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.freigabe.AnfrageFreigabeSubTab|In Zwischenablage kopieren##"),
							handler: 'onInZwischenablagekopieren',
							bind: {
								modeBehavior: '{copyButtonBehavior}',
								disabled: '{isNotCheckedAuswahl}'
							}
						})
					],
					bind: {
						store: '{bezugStore}',
						selection: '{selectedBezugRecord}'
					},
					columns: function () {
						let bonusSanktionierungAccess = this.lookupViewModel().get('bonusSanktionierungAccess');
						return HDSM.view.anfrage.detail.freigabe.AnfrageFreigabeSubTab.getColumns(bonusSanktionierungAccess);
					},
					listeners: {
						itemdblclick: 'onDblBezugClick',
						//cellclick: 'onBezugCellClick'
					}
				}]
			}]
		}]
	},
	// 	{
	// 	xtype: 'bcFormPanel',
	// 	style: 'background: #F1F1F1;',
	// 	bindToRecord: 'dataAnfrage',
	// 	markEditableFields: true,
	// 	layout: {
	// 		type: 'hbox',
	// 		align: 'stretch'
	// 	},
	// 	bind: {
	// 		hidden: '{dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.isRestrictedLayout.name + '}'
	// 	},
	// 	items: [{
	// 		xtype: 'fieldcontainer',
	// 		fieldLabel: HDSM.i18n.text.VORLAGEN,
	// 		labelWidth: 70,
	// 		labelStyle: 'vertical-align:top;padding-top:5px;',
	// 		layout: 'vbox',
	// 		flex: 1,
	// 		items: [{
	// 			xtype: 'container',
	// 			layout: {
	// 				type: 'vbox',
	// 				align: 'stretch'
	// 			},
	// 			items: [{
	// 				xtype: 'button',
	// 				text: HDSM.i18n.text.anfrage.field.kalkulation.LABEL,
	// 				disabled: true,
	// 				bind: {
	// 					modeBehavior: '{formButtonModeBehavior}'
	// 				},
	// 				handler: 'onFormDownload'
	// 			}]
	// 		}]
	// 	}, {
	// 		xtype: 'fieldcontainer',
	// 		fieldLabel: HDSM.i18n.text.FREIGABEDOKUMENTE,
	// 		labelWidth: 140,
	// 		labelStyle: 'vertical-align:top;padding-top:5px;',
	// 		layout: {
	// 			type: 'vbox',
	// 			align: 'stretch'
	// 		},
	// 		flex: 1,
	// 		items: [{
	// 			xtype: 'bcFileUploadField',
	// 			fieldLabel: HDSM.i18n.text.FREIGABE,
	// 			metadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.documentInfoAlsFreigabe,
	// 			downloadAllowed: true,
	// 			fileField: {
	// 				buttonText: 'Upload'
	// 			},
	// 			bind: {
	// 				disabled: '{wizard}',
	// 				modeBehavior: '{freigabeUploadModeBehavior}'
	// 			},
	// 			listeners: {
	// 				download: 'onFreigabeDownload'
	// 			}
	// 		}, {
	// 			xtype: 'bcFileUploadField',
	// 			fieldLabel: HDSM.i18n.text.anfrage.field.kalkulation.LABEL,
	// 			metadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.documentInfoAlsKalkulation,
	// 			downloadAllowed: true,
	// 			fileField: {
	// 				buttonText: 'Upload'
	// 			},
	// 			bind: {
	// 				modeBehavior: '{kalkulationUploadModeBehavior}',
	// 			},
	// 			listeners: {
	// 				download: 'onKalkulationDownload'
	// 			}
	// 		}]
	// 	}]
	// }
	]
});

// grid columns
HDSM.view.anfrage.detail.freigabe.AnfrageFreigabeSubTab.getColumns = function () {
	let getCol = BC.utils.ClassicGridUtils.getColumnByType,
		cols = [],
		itemOTO = HDSM.modelGen.anfrage.AnfrageBezugItemOTOModel.metadata;

	cols.push(
		{
			xtype: 'bcRowNumbererColumn'
		},
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.grid.col.anfrageBezieht.TITLE||Anfrage bezieht sich auf##"),
			width: 190,
			metadata: itemOTO.bezugType,
			renderer: 'onBezugTypeRender'
		}),
		getCol({
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.grid.col.bezugDetail.TITLE||Detailangaben/Links##"),
			flex: 1,
			metadata: itemOTO.bezugDetail,
			renderer: 'onBezugDetailRender'
		})
	);
	return cols;

};

/*
FGN:  KMHC651DGLU191539 (for idAnfrage: 27)
	TMAH251CAMJ145060



2022 / i10   (for idAnfrage: 94)
 */