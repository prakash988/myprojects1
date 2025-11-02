Ext.define('Ext.locale.de_DE.data.validator.Range', {
	override: 'Ext.data.validator.Range',

	config: {
		nanMessage: 'Muss numerisch sein',
		minOnlyMessage: 'Der Mindestwert für dieses Feld ist {0}',
		maxOnlyMessage: 'Der Maximalwert für dieses Feld ist {0}',
		bothMessage: 'Muss zwischen {0} und {1} liegen'
	}
});