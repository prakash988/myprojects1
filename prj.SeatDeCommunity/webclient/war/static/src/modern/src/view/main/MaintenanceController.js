/**
 * TODO - add description
 *
 * @author vladislav.kostka
 * @since 11. 6. 2019
 */
Ext.define('SDSC.view.main.MaintenanceController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscMaintenanceController',

	requires: [
		'SDSC.i18n'
	],

	painted: function () {
		var me = this,
			v = this.getView(),
			vm = this.getViewModel(),
			countdown = v.lookupReference('countdown'),
			/** @type {SDSC.session.MaintenanceInfoOTO} */
			maintenanceInfo = vm.get('maintenanceInfo');

		if (countdown && maintenanceInfo && maintenanceInfo.maintenanceActive && maintenanceInfo.maintenanceDurationInMilliseconds) {
			var vm = this.getViewModel();
			var startDate = Date.now();
			var endDate = startDate + maintenanceInfo.maintenanceDurationInMilliseconds;
			vm.set('endDate', endDate);
			vm.notify();
			me.createCountdown();
		}
	},

	createCountdown: function () {
		var me = this;
		var vm = me.getViewModel();
		var startDate = Date.now();
		var endDate = vm.get('endDate');
		var diffTime = endDate - startDate;
		vm.set('duration', diffTime);
		vm.notify();

		me.countdownCalculation();
		if (diffTime > 0) {
			setTimeout(Ext.bind(me.createCountdown, me), 60000);
		}
	},

	countdownCalculation: function () {
		var v = this.getView();
		var vm = this.getViewModel();
		var countdown = v.lookupReference('countdown');
		var duration = vm.get('duration');
		var _sec = 1000;
		var _min = _sec * 60;
		var _hour = _min * 60;
		var _day = _hour * 24;

		if (duration && duration >= _min) {
			var days = Math.floor(duration / _day);
			var hours = Math.floor((duration % _day) / _hour);
			var minutes = Math.floor(duration % _hour / _min);
			var result = this.countdownMsg(days, hours, minutes);
			if (result) {
				countdown.setHtml(result);
			}
		} else {
			countdown.setHtml('');
		}
	},

	countdownMsg: function (days, hours, minutes) {
		var result = null;

		if (days || hours || minutes) {

			result = SDSC.i18n.text.NUR_NOCH;

			if (days > 0) {

				result += ' ' + days.toString() + ' ';

				if (days === 1) {
					result += SDSC.i18n.text.TAG;
				} else {
					result += SDSC.i18n.text.TAGE;
				}
			}

			if (hours > 0) {

				if (days > 0) {
					result += ', ';
				}

				result += ' ' + hours.toString() + ' ';

				if (hours === 1) {
					result += SDSC.i18n.text.STUNDE;
				} else {
					result += SDSC.i18n.text.STUNDEN;
				}
			}

			if (minutes > 0) {

				if (days > 0 || hours > 0) {
					result += ' ';
					result += SDSC.i18n.text.UND;
				}

				result += ' ' + minutes.toString() + ' ';

				if (minutes === 1) {
					result += SDSC.i18n.text.MINUTE;
				} else {
					result += SDSC.i18n.text.MINUTEN;
				}
			}

		}

		if (result) {
			result += '...';
		}

		return result;
	}
});
