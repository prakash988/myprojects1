/**
 * Scheduler helper
 *
 * @author solan
 * @since 08-Feb-19
 */
Ext.define('HDSM.utils.SchedulerHelper', {
	uses: [
		'Sch.preset.Manager'
	],

	constructor: function () {
		this.presetFactory();
	},
	/**
	 * @returns {string}
	 */
	statics: {
		displayDateFormat: 'j. M. Y',
		displayDateFormatNumeric: 'j. n. Y',
		presetFactory: function () {
			if (Sch.preset.Manager) {
				Sch.preset.Manager.registerPreset('bcmonthview', {
					displayDateFormat: HDSM.utils.SchedulerHelper.displayDateFormat,
					timeResolution: {
						unit: Ext.Date.MONTH,
						increment: 1
					},
					headerConfig: {
						middle: {
							unit: Ext.Date.MONTH,
							renderer: function (start /*, end, cfg */) {
								return Ext.String.format(Ext.Date.format(start, 'M'));
							},
							align: 'center'
						}
					}
				});
			}
		},
		getPlanerUrlPrefix: function (ptype) {
			if (ptype) {
				switch (ptype.toLowerCase()) {
					case 'lw':
						return 'lwPlaner';
					case 'vfw':
						return 'vfwPlaner';
					case 'fbcvfw':
						return 'fbcVfwPlaner';
					case 'vfwf':
						return 'vfwFillialenPlaner';
					case 'asf':
						return 'asfPlaner';

				}
			}
			console.log('Undefined [Planer] type');
			return null;
		}
	},

});