/**
 * Main Controller
 *
 * @author vivek.gn
 * @since 7/29/2019
 */
Ext.define('SDBP.view.main.MainController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdbpMainController',

	requires: [
		'SDBP.component.main.MainTabPanel'
	],


	uses: [
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils',
		'SDBP.i18n',
		'SDBP.view.planning.monetary.PromoteActionBrowseTab'
	],


	afterLayout: function () {
		Ext.get('loading').fadeOut({
			duration: 1000
		});
	},


	afterRender: function () {
		var v = this.getView(),
			expirationWindow = v.lookupReference('expirationWindow');

		Ext.Ajax.on('requestcomplete', function (conn, response) {
			expirationWindow.setResponse(response);
		});
	},


	afterSessionExpiration: function () {
		this.logoutFromApplication(false, true);
	},

	onSessionRefresh: function () {
		var me = this,
			v = this.getView();

		v.setLoading(false);

		BC.utils.RequestUtils
			.ajax({
				url: 'login/keepAlive.json'
			})
			.then(function (result) {
				if (result.success) {
				} else {
					me.logoutFromApplication(false, false);
				}
			}, function () {
				me.logoutFromApplication(false, false);
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	onClickLinkAndDownloadPrivacyPolicyDocument: function (value) {
		return BC.utils.LinkUtils.generateLink(value, function () {
			BC.utils.ResourceUtils.downloadDocument(
				'system/readPrivacyPolicyDocument.downmedia',
				null,
				true
			);
		}, value);
	},

	logoutFromApplication: function (closeWindow, isTimeout) {
		var me = this,
			v = this.getView(),
			logoutFunction = function () {
				BC.utils.RequestUtils
					.ajax({
						url: 'login/logout.json',
						params: BC.utils.RequestUtils.encodeRequestParams({isTimeout: isTimeout}),
						method: 'GET'
					})
					.then(function () {
						// FF/Chrome does not allow to close user windows even using the following hack. Only logout takes place then. - other browsers will probably fix this hack as well
						if (!Ext.isGecko && !Ext.isChrome && closeWindow) {
							// The window can be closed by JS only if it has been opened by JS...
							window.open('', '_self', '');
							window.close();
						}

						BC.utils.MessageUtils.showMsgBox({
							type: BC.utils.MessageUtils.types.INFO,
							msg: SDBP.i18n.text.SIE_WURDEN_ABGEMELDET_
						});
					})
					.always(v.setLoading.bind(v, false))
					.done();
			};

		v.setLoading(true);

		if (!SDBP.component.main.MainTabPanel || SDBP.component.main.MainTabPanel.destroyed) {
			v.removeAll(true);
			logoutFunction();
		}

		SDBP.component.main.MainTabPanel.on({
			destroy: logoutFunction,
			scope: me,
			single: true
		});
		v.removeAll(true);

	},

	onLogout: function () {
		var me = this;
		BC.Msg.confirm(SDBP.i18n.text.ENDE, SDBP.i18n.text.MOCHTEN_SIE_WIRKLICH_ABGEMELDET_WERDEN_, function (btn) {
				if (btn === 'yes') {
					// logout user
					me.logoutFromApplication(true, false);
				}
			}
		);
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onPromoteAction: function (component, e) {
		SDBP.MainTabPanel.openTab({ xtype: 'sdbpPromoteActionBrowseTab' });
	}

});
