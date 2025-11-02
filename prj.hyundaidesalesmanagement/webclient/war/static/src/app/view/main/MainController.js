/**
 * This class is the controller for the main view for the application. It is specified as
 * the "controller" of the Main view class.
 */
Ext.define('HDSM.view.main.MainController', {
	extend: 'Ext.app.ViewController',

	alias: 'controller.hdsmMainController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.MessageUtils',
		'BC.utils.StringUtils',
		'HDSM.i18n',
		'HDSM.modelGen.session.BenutzerActionPermissionsOTOModel',
		'HDSM.modelGen.session.BenutzerSessionInfoOTOModel',
		'HDSM.utils.SchedulerHelper',
		'HDSM.view.vbmonitor.browse.VbMonitorBrowseTab'
	],

	uses: [
		'BC.utils.RequestUtils'
	],

	routes: {
		'vbMonitor': 'onVbMonitor'
	},

	onVbMonitor: () => {
		// template pattern for routing usage in HMD SMS
		/* LPTASK juraj.mosko 03.04.2019 11:53 duplicate of part of NorthHeaderPanel.js, refactor for having only single implementation */
		const rights = BC.Benutzer.rights;
		let rightsPlaner = {};

		if (rights && rights.BCnVfwPlanerRecht) {
			rightsPlaner = rights.BCnVfwPlanerRecht;
		}

		if (rightsPlaner.BROWSE.permissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			HDSM.view.main.MainTabPanel.openTab({
				xtype: 'hdsmVbMonitorBrowseTab'
			})
		}
	},

	resolvePlanerPermission: (data) => {
		const permissionMetadata = BC.EnumMetadata.permissionLevel.constants.ENABLED.name;
		let permission = 'HIDDEN';
		if (data) {
			if ((data.ACCESS && data.ACCESS.permissionLevel === permissionMetadata) || (data.BROWSE && data.BROWSE.permissionLevel === permissionMetadata)) {
				permission = permissionMetadata;
			}
		}
		return permission;
	},

	onRender: function () {
		HDSM.utils.SchedulerHelper.presetFactory();
		const me = this;
		const vm = me.getViewModel();

		BC.utils.RequestUtils
			.ajax({
				url: 'login/readBenutzerSessionInfo.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					/**
					 * @type{HDSM.session.BenutzerSessionInfoOTO} data
					 */
					const data = result.data;
					const systemMessageData = data.systemMessage;
					const metadata = HDSM.modelGen.session.BenutzerSessionInfoOTOModel.metadata;
					const permissionMetadata = HDSM.modelGen.session.BenutzerActionPermissionsOTOModel.metadata;
					const lwPlanerPermission = me.resolvePlanerPermission(data.rights.BCnLwPlanerRecht);
					const afsPlanerPermission = me.resolvePlanerPermission(data.rights.BCnAusstellungsfahrzeugPlanerRecht);
					const vfwPlanerPermission = me.resolvePlanerPermission(data.rights.BCnVfwPlanerRecht);
					const vfwFilialenPlanerPermission = me.resolvePlanerPermission(data.rights.BCnVfwFillialenPlanerRecht);
					const fbcVfwPlanerPermission = me.resolvePlanerPermission(data.rights.BCnFbcVfwPlanerRecht);
					const vbMonitorPermission = me.resolvePlanerPermission(data.rights.BCnVbMonitorRecht);
					const reportArchivePermission = me.resolvePlanerPermission(data.rights.BCnReportArchivRecht);
					const meineFzgPermission = me.resolvePlanerPermission(data.rights.BCnMeineFahrzeugeRecht);
					const haendlerPermission = me.resolvePlanerPermission(data.rights.BCnHaendlerRecht);
					const retailForecastVertriebKanalPermission = me.resolvePlanerPermission(data.rights.BCnRetailForecastVertriebKanalRecht);
					const retailForecastLimitZielePermission = me.resolvePlanerPermission(data.rights.BCnRetailForecastLimitZielRecht);
					const retailForecastErfassungPermission = me.resolvePlanerPermission(data.rights.BCnRetailForecastErfassungRecht);
					const retailForecastUebersichtPermission = me.resolvePlanerPermission(data.rights.BCnRetailForecastUebersichRecht);
					const kundenauftragsbankPermission = me.resolvePlanerPermission(data.rights.BCnKundenauftragsbankRecht);
					const anfragePermission = me.resolvePlanerPermission(data.rights.BCnAnfrageRecht);
					const anfrageAnlassPermission = me.resolvePlanerPermission(data.rights.BCnAnfrageAnlassRecht);
					const kulanzquotePermission = me.resolvePlanerPermission(data.rights.BCnKulanzquoteRecht);
					const penetrationsRatePermission = me.resolvePlanerPermission(data.rights.BCnPenetrationsRateRecht);

					vm.set(metadata.rights.name, data.rights);
					vm.set('lwPlanerPermission', lwPlanerPermission);
					vm.set('afsPlanerPermission', afsPlanerPermission);
					vm.set('vfwPlanerPermission', vfwPlanerPermission);
					vm.set('vfwPlanerPermission', vfwPlanerPermission);
					vm.set('vfwFilialenPlanerPermission', vfwFilialenPlanerPermission);
					vm.set('fbcVfwPlanerPermission', fbcVfwPlanerPermission);
					vm.set('vbMonitorPermission', vbMonitorPermission);
					vm.set('reportArchivePermission', reportArchivePermission);
					vm.set('meineFzgPermission', meineFzgPermission);
					vm.set('haendlerPermission', haendlerPermission);
					vm.set('retailForecastVertriebKanalPermission', retailForecastVertriebKanalPermission);
					vm.set('retailForecastLimitZielePermission', retailForecastLimitZielePermission);
					vm.set('retailForecastErfassungPermission', retailForecastErfassungPermission);
					vm.set('retailForecastUebersichtPermission', retailForecastUebersichtPermission);
					vm.set('kundenauftragsbankPermission', kundenauftragsbankPermission);
					vm.set('anfragePermission', anfragePermission);
					vm.set('anfrageAnlassPermission', anfrageAnlassPermission);
					vm.set('kulanzquotePermission', kulanzquotePermission);
					vm.set('penetrationsRatePermission', penetrationsRatePermission);
					vm.set(
						permissionMetadata.changeBenutzerRollePermissionLevel.name,
						data.benutzerActionPermissions.changeBenutzerRollePermissionLevel
					);
					vm.set(
						permissionMetadata.viewBenutzerListPermissionLevel.name,
						data.benutzerActionPermissions.viewBenutzerListPermissionLevel
					);

					if (!Ext.isEmpty(systemMessageData)) {
						const systemMessageCode = systemMessageData.systemMessageCode;
						throw `${BC.i18n.Localizator.createKey("HDSM.i18n", "Nicht unterstützte Nachricht##")} ${systemMessageCode}!`;
					}
				}
			})
			.done();


		BC.utils.RequestUtils
			.ajax({
				url: 'system/getDatenstand.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					/**
					 * @type{HDSM.system.DatenverarbeitungDatenstandOTO} data
					 */
					const data = result.data;
					vm.set('data', data);
				}
			})
			.done();

		let intervalHandle = setInterval(function () {
			BC.utils.RequestUtils
				.ajax({
					url: 'system/getDatenstand.json',
					tContext: vm.get('tContext')
				})
				.then(function (result) {
					if (result.success) {
						/**
						 * @type{HDSM.system.DatenverarbeitungDatenstandOTO} data
						 */
						const data = result.data;
						vm.set('data', data);
					}
				})
				.done();
		}, 900000);

		BC.utils.RequestUtils
			.ajax({
				url: 'system/readHomeNachricht.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					const data = result.data;
					if (data && data.processId) {
						BC.utils.MessageUtils.showMsgBox({
							title: HDSM.i18n.text.NACHRICHT,
							msg: BC.utils.StringUtils.replaceAll(data.processId, '\\n', '<br/>'),
							type: BC.utils.MessageUtils.types.INFO
						});
					}
				}
			})
			.done();
	},

	/**
	 * Change benutzer context by clicking on 'Role' top toolbar button
	 */
	changeBenutzerLoginPossibilities: function () {
		this.getView().getBenutzerRolleDialog().show();
	},

	onLogout: function () {

		const me = this;
		BC.Msg.confirm(HDSM.i18n.text.ENDE, HDSM.i18n.text.MOCHTEN_SIE_WIRKLICH_ABGEMELDET_WERDEN_, function (btn) {

				if (btn === 'yes') {
					// logout benutzer
					me.logoutFromApplication();

				}
			}
		);
	},

	logoutFromApplication: function () {
		const v = this.getView();
		const vm = this.getViewModel();
		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'login/logout.json',
				tContext: vm.get('tContext'),
				method: 'GET'
			})
			.then(function (result) {
				if (result.success) {
					window.location.reload(true);
				}
			})
			.done();
	},

	showDatensatnd: function () {
		const vm = this.getViewModel();

		BC.utils.RequestUtils
			.ajax({
				url: 'system/getDatenstand.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					/**
					 * @type{HDSM.system.DatenverarbeitungDatenstandOTO} data
					 */
					const data = result.data;
					vm.set('data', data);
				}
			})
			.done();

		let data = vm.get('data');
		let msg = 'Der letzte importierte Datenstand ' + data.lastImportedDatenstand + ' wurde am ' +
			data.timestampWhenLastImportedDatenstandWasPreparedForImportByHmdIt + ' zum Import bereitgestellt und am ' +
			data.timestampWhenLastImportedDatenstandWasImportedForTheFirstTime + ' importiert.</br>';

		if (data.newerNotImportedDatenstand === null) {
			msg += 'Es steht aktuell kein neuer Datenstand zum Import bereit.';
		} else {
			msg += 'Es steht ein neuer Datenstand ' + data.newerNotImportedDatenstand + ' seit ' + data.timestampWhenNewerNotImportedDatenstandWasPreparedForImportByHmdIt + ' zum Import bereit.';
		}

		BC.utils.MessageUtils.showMsgBox({
			title: HDSM.i18n.text.DATENSTAND,
			msg: msg,
			type: BC.utils.MessageUtils.types.INFO
		});
	}
});
