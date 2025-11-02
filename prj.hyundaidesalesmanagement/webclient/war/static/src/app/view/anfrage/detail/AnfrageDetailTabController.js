/**
 * Anfrage detail tab controller
 *
 * @author roman.klimes
 * @since 01.08.2016
 */
Ext.define('HDSM.view.anfrage.detail.AnfrageDetailTabController', {
	extend: 'HDSM.view.anfrage.detail.AnfrageCommonTabController',
	alias: 'controller.hdsmAnfrageDetailTabController',

	uses: [
		'BC.EnumMetadata'
	],


	destroyMe: Ext.emptyFn,
	KULANZ_TAB_PERMISSION_NAME: 'KULANZ_SUBTAB',

	onRefresh: function () {
		this.readData();
	},

	readData: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			/** @type HDSM.anfrage.AnfrageBasicInfoRequestITO */
			params = {};

		params.idAnfrage = vm.get('idAnfrage');
		params.idHaendler = vm.get('idHaendler');
		params.anlass = null; //vm.get('anlass');
		params.istAnfrage = null;

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'anfrage/readBasicInfo.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type HDSM.anfrage.AnfrageBasicInfoOTO */
				const data = result.data;

				if (result.success && data) {

					const permissions = {
						GRUNDLAGEN_SUBTAB: BC.EnumMetadata.permissionLevel.constants.ENABLED.name,
						FREIGABE_SUBTAB: BC.EnumMetadata.permissionLevel.constants.ENABLED.name,
						KULANZ_SUBTAB: data.kulanzTabPermission === BC.EnumMetadata.permissionLevel.constants.DISABLED.name
							? BC.EnumMetadata.permissionLevel.constants.HIDDEN.name    // override DISABLED permission
							: data.kulanzTabPermission,
						HISTORIE_SUBTAB: BC.EnumMetadata.permissionLevel.constants.ENABLED.name,
					};

					vm.set('permissions', permissions);

					view.lookupReference('iconIsAnfrage').setHidden(true);

					vm.set('idAnfrage', data.idAnfrage);
					delete data.idAnfrage;
					vm.set('dataAnfrage', data);
				}
			})
			.always(view.setLoading.bind(view, false))
			.done();

		let dataAnfrage = vm.get('dataAnfrage');
		//if subTab 'Anfrage' exists - we need to refresh it every time the user clicks on the 'Aktualisieren' btn
		if (dataAnfrage && !dataAnfrage.istAnfrage) {
			const idAnfrageWertigkeitSubTab = this.lookupReference('slaveTabPanel').items.keys[2];
			const hdsmAnfrageWertigkeitSubTab = Ext.getCmp(idAnfrageWertigkeitSubTab);
			hdsmAnfrageWertigkeitSubTab.getController().onRefresh();
		}
	},

	//It manages Edit button
	onEdit: function () {
		const vm = this.getViewModel();
		vm.set('masterTabMode', BC.utils.BehaviorUtils.modes.edit);

		//for calling refresh function on subTab Bezuge
		const hdsmAnfrageFreigabeSubTab = this.findTab('hdsmAnfrageFreigabeSubTab');
		//const idAnfrageFreigabeSubTab = this.lookupReference('slaveTabPanel').items.keys[1];
		//const  hdsmAnfrageFreigabeSubTab = Ext.getCmp(idAnfrageFreigabeSubTab);

		if (hdsmAnfrageFreigabeSubTab) {
			hdsmAnfrageFreigabeSubTab.getController().onRefresh();
		}
	},

	//It manages Cancel button
	onCancel: function () {
		const me = this,
			vm = me.getViewModel();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT, function (choice) {
			if (choice === 'yes') {
				vm.set('masterTabMode', BC.utils.BehaviorUtils.modes.view);
				if (vm.get('defaultActiveTabPermissionName') === me.KULANZ_TAB_PERMISSION_NAME) {
					vm.set('defaultActiveTabPermissionName', null)
				}
				me.onRefresh();
			}
		});
	},

	//It manages FS-AG send mail button
	// onFsAgSendMail: function () {
	// 	const me = this,
	// 		view = me.getView(),
	// 		vm = me.getViewModel();
	//
	// 	BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE,HDSM.i18n.text.CONFIRM_FS_AG_EMAIL, function (choice) {
	// 		if (choice === 'yes') {
	//
	// 			view.setLoading(true);
	//
	// 			BC.utils.RequestUtils
	// 				.ajax({
	// 					url: 'anfrage/sendFsAgMail.json',
	// 					tContext: vm.get('tContext'),
	// 					params: {
	// 						idAnfrage: vm.get('idAnfrage'),
	// 						changeTimestamp: vm.get('dataAnfrage.' +HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.changeTimestamp.name)
	// 					}
	// 				})
	// 				.then(function (result) {
	// 					if (result.success) {
	// 						me.onRefresh();
	// 					}
	// 					view.setLoading(false);
	// 				})
	// 				.done();
	// 		}
	// 	});
	// },

	//It manages Anfragetyp ändern button
	// onAnfragetypChange: function () {
	// 	var me = this,
	// 		vm = me.getViewModel(),
	// 		dialog = me.getView().getAnfragetypDialog(),
	// 		/** @type HDSM.anfrage.AnfrageBasicInfoOTO */
	// 		dataAnfrage = vm.get('dataAnfrage');
	//
	// 	vm.set('anfrageTypBackup', dataAnfrage.anfrageTyp);
	// 	vm.set('bereichBackup', dataAnfrage.bereich);
	// 	vm.set('anlassBackup', dataAnfrage.anlass);
	// 	dialog.show();
	// },
	//
	// onAnfragetypDialogOk: function () {
	// 	var me = this,
	// 		vm = me.getViewModel(),
	// 		dialog = me.getView().getAnfragetypDialog();
	//
	// 	BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE,HDSM.i18n.text.anfrage.msg.confirmAnfragetypChange.TEXT, function (choice) {
	// 		if (choice === 'yes') {
	// 			BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE,
	// 				BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.msg.confirmAnlassChange.TEXT||Der Anlass oder der Bereich sollte geändert werden. Die Änderung würde zur Neuinitialisierung der Freigabeliste leiten. Möchten Sie fortsetzen?##"),
	// 				function (choice) {
	// 				if (choice === 'yes') {
	// 					me.onStatusDialogOk();
	// 					vm.set('anfrageTypBackup', null);
	// 					vm.set('bereichBackup', null);
	// 					vm.set('anlassBackup', null);
	// 					dialog.hide();
	// 				}
	// 			});
	// 		}
	// 	});
	// },
	//
	// onAnfragetypDialogCancel: function () {
	// 	var me = this,
	// 		vm = me.getViewModel(),
	// 		dialog = me.getView().getAnfragetypDialog(),
	// 		itemOTO =HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata;
	//
	// 	//Cancel editing
	// 	vm.set('dataAnfrage.' + itemOTO.anfrageTyp.name, vm.get('anfrageTypBackup'));
	// 	vm.set('dataAnfrage.' + itemOTO.bereich.name, vm.get('bereichBackup'));
	// 	vm.set('dataAnfrage.' + itemOTO.anlass.name, vm.get('anlassBackup'));
	// 	vm.set('anfrageTypBackup', null);
	// 	vm.set('bereichBackup', null);
	// 	vm.set('anlassBackup', null);
	// 	dialog.hide();
	// },

	onBereichAnfrageTypChange: function (combo) {
		const me = this,
			vm = me.getViewModel();
		if (combo.hasFocus) {
			vm.set('dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.anlass.name, null);
		}
	},

	//It manages Save button
	onSave: function () {
		const me = this,
			vm = me.getViewModel();

		//If there is a permission status dialog will appear (the same effect as Status button)
		// if (BC.utils.BehaviorUtils.isEnabled(vm.get('permissions.' +HDSM.ManualRechtMetadata.ANFRAGE.STATUS_DIALOG_ACCESS.name))) {
		this.onStatusChange();
		// }
		// //Otherwise application proceeds as if the user clicked OK in a status dialog (of course without any changes there)
		// else
		//{
		//	this.onStatusDialogOk();
		//}
		if (vm.get('defaultActiveTabPermissionName') === me.KULANZ_TAB_PERMISSION_NAME) {
			vm.set('defaultActiveTabPermissionName', null)
		}
	},

	// onParkItem: function () {
	// 	 HDSM.view.main.Parkplatz.fireEvent('parkitem', this.getView(), {
	// 		typ:HDSM.EnumMetadata.system.ModuleType.constants.ANFRAGE_DETAIL.name,
	// 		id: this.getViewModel().get('idAnfrage')
	// 	});
	// },

	/** @private */
	findTab: function (tabName) {
		const tabPanel = this.getView();
		return tabPanel.down(tabName);
	},

	// /**
	//  *
	//  * @param {boolean} istGesperrt
	//  * @param {boolean} idAnfrage
	//  * @param tContext
	//  * @param {Function} callback
	//  */
	// doLock: function (istGesperrt, idAnfrage, tContext, callback) {
	// 	const me = this,
	// 		view = this.getView(),
	// 		params = {
	// 			istGesperrt: istGesperrt,
	// 			idAnfrage: idAnfrage
	// 		};
	//
	// 	view.setLoading(true);
	// 	BC.utils.RequestUtils
	// 		.ajax({
	// 			url: 'anfrage/saveEntsperren.json',
	// 			tContext: tContext,
	// 			params: BC.utils.RequestUtils.encodeRequestParams(params)
	// 		})
	// 		.then(function (result) {
	//
	// 		})
	// 		.always(function () {
	// 				view.setLoading.bind(view, false);
	// 				if (Ext.isFunction(callback)) {
	// 					callback();
	// 				}
	// 			}
	// 		)
	// 		.done();
	// },

	// onEntsperrenClick: function () {
	// 	const vm = this.getViewModel(),
	// 		view = this.getView();
	//
	// 	this.doLock(vm.get('dataAnfrage.gesperrtAm') == null,
	// 		vm.get('idAnfrage'),
	// 		vm.get('tContext'),
	// 		function () {
	// 			setTimeout(function () {
	// 				view.down( 'hdsmAnfrageGrundlagenSubTab').getController().onReload();
	// 			}, 0);  // postpone because of busy indicator
	// 		});
	// },


	onKulanzChange: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			permission = vm.get('permissions'),
			/** @type HDSM.anfrage.AnfrageBasicInfoOTO */
			dataAnfrage = vm.get('dataAnfrage');

		if (dataAnfrage.istAnfrage) {
			BC.Msg.confirm({
				title: BC.i18n.text.common.dlg.confirm.TITLE,
				msg: BC.i18n.Localizator.createKey("HDSM.i18n", "$$INFO_FOR_ANFRAGE_WITHOUT_ANFRAGE||Möchten Sie dieser Anfrage die Kulanzfunktion hinzufügen? ##"),
				buttonText: {
					ok: BC.i18n.Localizator.createKey("HDSM.i18n", "$$COMMON.BTN.YES.LABEL||Ja##"),
					cancel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$COMMON.BTN.ABBRECHEN.LABEL||Abbrechen##")
				},
				fn: function (choice) {
					if (choice === 'ok') {
						vm.set(`dataAnfrage.${HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.istAnfrage.name}`, false);

						permission[me.KULANZ_TAB_PERMISSION_NAME] = BC.EnumMetadata.permissionLevel.constants.ENABLED.name;
						vm.set('permissions', Ext.clone(permission));

						view.lookupReference('iconIsAnfrage').setHidden(false);

						vm.set('anfrageButton', true);

						vm.set('defaultActiveTabPermissionName', me.KULANZ_TAB_PERMISSION_NAME);
					}
				}
			})
		} else {
			BC.Msg.confirm({
				title: BC.i18n.text.common.dlg.confirm.TITLE,
				msg: BC.i18n.Localizator.createKey("HDSM.i18n", "INFO_FOR_ANFRAGE_WITH_ANFRAGE||Möchten Sie die Kulanzfunktion von dieser Anfrage entfernen?##"),
				buttonText: {
					ok: BC.i18n.Localizator.createKey("HDSM.i18n", "$$COMMON.BTN.YES.LABEL||Ja##"),
					cancel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$COMMON.BTN.ABBRECHEN.LABEL||Abbrechen##")
				},
				fn: function (choice) {
					if (choice === 'ok') {
						vm.set(`dataAnfrage.${HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.istAnfrage.name}`, true);

						permission[me.KULANZ_TAB_PERMISSION_NAME] = BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
						vm.set('permissions', Ext.clone(permission));

						view.lookupReference('iconIsAnfrage').setHidden(true);

						vm.set('anfrageButton', true);

						vm.set('defaultActiveTabPermissionName', 'GRUNDLAGEN_SUBTAB');
					}
				}
			})
		}
	},
	destroy: function () {
		this.destroyMe();
		this.callParent();
	}
});