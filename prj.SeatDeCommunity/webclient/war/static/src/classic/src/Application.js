/**
 * Classic application entry point.
 *
 * @author jan.milota
 * @since 24.09.2015
 */
Ext.define('SDSC.Application', {
	extend: 'SDSC.AbstractApplication',

	requires: [
		'SDSC.view.login.Login',
		'SDSC.view.main.Main',
		'SDSC.view.slotmachine.main.SlotMachineMain',
		'SDSC.EnumMetadata'
	],

	launchLogin: function () {
		Ext.create('SDSC.view.login.Login');
	},

	/**
	 *
	 * @param {SDSC.session.UserSessionInfoOTO} userSessionInfo
	 */
	launchMain: function (userSessionInfo) {

		var applicationModule = BC.applicationModule,
			cApplicationModule = SDSC.EnumMetadata.system.ApplicationModule.constants;

		if (applicationModule === cApplicationModule.COMMUNITY.name) {
			Ext.create('SDSC.view.main.Main', { viewModel: { data: { userSessionInfo: userSessionInfo } } });
			/* HPTASK simon.kohout 01.08.2017 10:12 Create new module for slot machine? */
		} else if (applicationModule === cApplicationModule.SALESMAN.name) {
			Ext.create('SDSC.view.slotmachine.main.SlotMachineMain', { viewModel: { data: { userSessionInfo: userSessionInfo } } });
		} else {
			throw 'Unsupported application module [' + applicationModule + '] !';
		}
	}
});