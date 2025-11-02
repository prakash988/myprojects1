/**
 * The main application class. An instance of this class is created by app.js when it
 * calls Ext.application(). This is the ideal place to handle application launch and
 * initialization details.
 */
Ext.define('PSAFS.AbstractApplication', {
	extend: 'BC.Application',

	name: 'PSAFS',

	launch: function () {
		if (Object.keys(BC.User).length === 0){
			this.launchLogin();
		}else{
			this.launchMain();
		}
	},

    onAppUpdate: function () {
        Ext.Msg.confirm('Application Update', 'This application has an update, reload?',
            function (choice) {
                if (choice === 'yes') {
                    window.location.reload();
                }
            }
        );
    },

	launchMain: function () {

	},

	launchLogin: function(){

	}
});
