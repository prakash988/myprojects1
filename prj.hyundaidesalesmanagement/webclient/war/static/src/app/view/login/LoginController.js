/**
 * HDSM implementation of Login controller for login and role dialog
 *
 * @author adam.dressler
 * @since 26.09.2017
 */
Ext.define('HDSM.view.login.LoginController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.hdsmLoginController',

	uses: [
		'BC.utils.RequestUtils',
		'HDSM.i18n',
		'HDSM.modelGen.session.BenutzerLoginPossibilityOTOModel'
	],

	/**
	 * Initialize rollen store with items loaded from benutzer rollen.
	 * @param {HDSM.session.BenutzerLoginPossibilityOTO[]} benutzerLoginPossibilities Benutzer rollen
	 */
	initializeRolleStore: function (benutzerLoginPossibilities) {
		if (benutzerLoginPossibilities) {
			const vm = this.getViewModel();
			benutzerLoginPossibilities.forEach(item => {
				item.rolle = item.benutzerRolle.text;
			});
			this.getViewModel().getStore('rollenStore').setData(benutzerLoginPossibilities);
		}
	},

	onBeforeRender: function () {
		Ext.get('loading').fadeOut({
			duration: 100
		});

		const vm = this.getViewModel();
		const view = this.getView();
		vm.set('defaultLogin', {
			name: BC.loginDefaultUserName,
			password: BC.loginDefaultUserPswd
		});
		vm.set('name', BC.loginDefaultUserName);
		vm.set('password', BC.loginDefaultUserPswd);
		vm.set('loginFieldLabel', 'Login-Name');

		if (BC.benutzerHasMultipleRollen) {
			const url = 'login/readBenutzerLoginPossibilities.json';
			view.setLoading(true);
			BC.utils.RequestUtils
				.ajax({
					method: "POST",
					tContext: vm.get('tContext'),
					url: url
				})
				/**
				 * @param result Ajax request response data.
				 * @param result.benutzerLoginPossibilities List of roles for current benutzer.
				 */
				.then(result => {
					if (result.success && result.benutzerLoginPossibilities) {
						this.initializeRolleStore(result.benutzerLoginPossibilities);
						// view is the login role dialog, initialize combo
						const view = this.getView();
						const combo = view.lookupReference('benutzerRolle');
						this.setRollenComboDefaultValue(combo);
					}
					view.setLoading(false);
				})
				.done();
		}
	},

	onSpecialKey: function (field, e) {
		if (e.getKey() == e.ENTER) {
			this.onLoginClick();
		}
	},

	onLoginClick: function () {
		// login username password dialog is currently used just for access of sso login
		// for using to login to application use:
		//   this.authenticateAndResolve('login/authenticate.json', this.standardLoginSuccessCallback);
		this.authenticateAndResolve('login/authenticateForSsoLogin.json', this.ssoLoginSuccessCallback.bind(this));
	},

	authenticateAndResolve: function (url, successCallback) {
		const view = this.getView();
		const vm = this.getViewModel();
		const params = {
			loginName: vm.get('name'),
			password: vm.get('password')
		};

		view.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				method: "POST",
				url: url,
				tContext: vm.get('tContext'),
				params: params
			})
			/**
			 * @param result Ajax request response data.
			 * @param result.benutzerLoginPossibilities List of roles for current benutzer.
			 */
			.then(result => {
				successCallback(result);

				view.setLoading(false);
			})
			.done();
	},

	onSpecialKeyRollen: function (field, e) {
		if (e.getKey() == e.ENTER) {
			this.onRolleSelection();
		}
	},

	onRolleSelection: function () {
		const vm = this.getViewModel();
		const view = this.getView();
		view.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				method: "POST",
				tContext: vm.get('tContext'),
				url: 'login/login.json',
				params: {
					benutzerRolle: this.getViewModel().get(
						`benutzerRolleSelection.${HDSM.modelGen.session.BenutzerLoginPossibilityOTOModel.metadata.benutzerRolle.name}.id`
					),
					forceLogout: true
				}
			})
			.then(result => {
				if (result.success) {
					window.location.reload(true);
				}
				view.setLoading(false);
			})
			.done();
	},

	standardLoginSuccessCallback(result) {
		if (result.success && result.benutzerLoginPossibilities) {
			this.initializeRolleStore(result.benutzerLoginPossibilities);

			if (result.benutzerLoginPossibilities.length === 1) {
				window.location.reload(true);
			} else {
				this.getView().getBenutzerRollenDialogFromLogin().show();
			}
			this.getView().getEl().hide()
		}
	},

	ssoLoginSuccessCallback(result) {
		const vm = this.getViewModel();
		if (result.success && result.authenticationSuccess) {
			vm.set('loginErrorMessage', null);
			window.location.reload(true);
		} else {
			vm.set('loginErrorMessage', HDSM.i18n.text.UNGULTIGE_ANMELDEINFORMATIONEN_);
		}
	},

	setRollenComboDefaultValue: function (combo) {
		const vm = this.getViewModel();
		const store = vm.getStore('rollenStore');
		if (combo && store) {
			const firstRolle = store.getAt(0);
			if (firstRolle) {
				// preselect first value from store
				combo.setValue(firstRolle.getData());
			}
		}
	}
});
