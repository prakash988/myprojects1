-- Befor you run this query in SSMS, switch to SQLCMD Mode (Query / SQLCMD Mode).
-- And then set the correct path at the top of the script.

SET NOCOUNT ON 
GO 

:on error exit 

:setvar path "c:\Zal\HMD\Fahrzeughistorie\Split\"
:r $(path)\Fahrzeughistorie.001 
:r $(path)\Fahrzeughistorie.002
:r $(path)\Fahrzeughistorie.003
:r $(path)\Fahrzeughistorie.004
:r $(path)\Fahrzeughistorie.005
:r $(path)\Fahrzeughistorie.006
:r $(path)\Fahrzeughistorie.007
:r $(path)\Fahrzeughistorie.008
:r $(path)\Fahrzeughistorie.009
:r $(path)\Fahrzeughistorie.010
:r $(path)\Fahrzeughistorie.011
:r $(path)\Fahrzeughistorie.012
:r $(path)\Fahrzeughistorie.013
:r $(path)\Fahrzeughistorie.014
:r $(path)\Fahrzeughistorie.015
:r $(path)\Fahrzeughistorie.016
:r $(path)\Fahrzeughistorie.017
:r $(path)\Fahrzeughistorie.018
:r $(path)\Fahrzeughistorie.019
:r $(path)\Fahrzeughistorie.020
:r $(path)\Fahrzeughistorie.021
:r $(path)\Fahrzeughistorie.022
:r $(path)\Fahrzeughistorie.023
:r $(path)\Fahrzeughistorie.024
:r $(path)\Fahrzeughistorie.025
:r $(path)\Fahrzeughistorie.026
:r $(path)\Fahrzeughistorie.027
:r $(path)\Fahrzeughistorie.028
:r $(path)\Fahrzeughistorie.029
:r $(path)\Fahrzeughistorie.030
:r $(path)\Fahrzeughistorie.031
:r $(path)\Fahrzeughistorie.032
:r $(path)\Fahrzeughistorie.033
:r $(path)\Fahrzeughistorie.034
:r $(path)\Fahrzeughistorie.035
:r $(path)\Fahrzeughistorie.036
:r $(path)\Fahrzeughistorie.037
:r $(path)\Fahrzeughistorie.038
:r $(path)\Fahrzeughistorie.039
:r $(path)\Fahrzeughistorie.040
:r $(path)\Fahrzeughistorie.041
:r $(path)\Fahrzeughistorie.042
:r $(path)\Fahrzeughistorie.043
:r $(path)\Fahrzeughistorie.044
:r $(path)\Fahrzeughistorie.045
:r $(path)\Fahrzeughistorie.046
:r $(path)\Fahrzeughistorie.047
:r $(path)\Fahrzeughistorie.048
:r $(path)\Fahrzeughistorie.049
:r $(path)\Fahrzeughistorie.050
:r $(path)\Fahrzeughistorie.051
:r $(path)\Fahrzeughistorie.052
:r $(path)\Fahrzeughistorie.053
*/

-- select count(*) from imp.Fahrzeughistorie with(nolock)
-- 615 011