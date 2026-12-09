    package main;

    import java.awt.event.KeyEvent;
    import java.awt.event.KeyListener;

    public class KeyHandler implements KeyListener {

        GamePanel gp;

        public boolean upPressed, downPressed, leftPressed, rightPressed,spacePressed, shiftPressed;
        public boolean enterPressed = false;

        public KeyHandler(GamePanel gp){
            this.gp = gp;
        }

        @Override
        public void keyPressed(KeyEvent e) {

            int code = e.getKeyCode();
            //TitleState
            if(gp.gameState==gp.titleState){
                if(gp.ui.titleScreenState==0){
    if(code == KeyEvent.VK_W){
            gp.ui.commandNum--;
            if(gp.ui.commandNum<0){
                gp.ui.commandNum=1;
            }
            gp.playSE(9);

            }
            if(code == KeyEvent.VK_S){
    gp.ui.commandNum++;
    if(gp.ui.commandNum>1){
        gp.ui.commandNum=0;
    }   gp.playSE(9);
        }


    if(code==KeyEvent.VK_ENTER){
        if(gp.ui.commandNum==0){
        gp.gameState=gp.playState;
    gp.playMusic(0);      
        }
            if(gp.ui.commandNum==1){
        System.exit(0);
        }
                } 
                
    }
            else if(gp.ui.titleScreenState==1){
    if(code == KeyEvent.VK_W){
            gp.ui.commandNum--;
            if(gp.ui.commandNum<0){
                gp.ui.commandNum=3;
            }
            }
            if(code == KeyEvent.VK_S){
    gp.ui.commandNum++;
    if(gp.ui.commandNum>3){
        gp.ui.commandNum=0;
    }  
        }
            }
        }
        else if(gp.gameState==gp.gameOverState){
            gameOverstate(code);
        }
        
            if(code == KeyEvent.VK_W){
                upPressed = true;
            }
            if(code == KeyEvent.VK_S){
                downPressed = true;
            }
            if(code == KeyEvent.VK_A){
                leftPressed = true;
            }
            if(code == KeyEvent.VK_D){
                rightPressed = true;
            }
            if(code == KeyEvent.VK_ENTER){
                enterPressed = true;
                if(gp.gameState == gp.dialogueState) {
                    gp.gameState = gp.playState;
                    enterPressed = false;
                }
            }
            if(code==KeyEvent.VK_SPACE){
                    spacePressed=true;

                }
            if(code==KeyEvent.VK_SHIFT){
                    shiftPressed=true;

                }
            if(code == KeyEvent.VK_ESCAPE){
                if(gp.gameState == gp.playState){
                    gp.gameState = gp.pauseState;
                }
            
                else if(gp.gameState == gp.pauseState){
                    gp.gameState = gp.playState;
                }
                
            }
            
        
    }
    public void gameOverstate(int code){
    if(code==KeyEvent.VK_W){
    gp.ui.commandNum--;
    if(gp.ui.commandNum<0){
        gp.ui.commandNum=1;
    }
    gp.playSE(9);
    }
    if(code==KeyEvent.VK_S){
        gp.ui.commandNum++;
    if(gp.ui.commandNum>1){
        gp.ui.commandNum=0;
    }
    gp.playSE(9);
    }
    if(code==KeyEvent.VK_ENTER){ 
        if(gp.ui.commandNum==0){
            gp.gameState=gp.playState;
            gp.retry();
        }
        else if(gp.ui.commandNum==1){
            gp.gameState=gp.titleState;
            gp.restart();

        }
    }


        

    }
        @Override
        public void keyReleased(KeyEvent e) {
            int code = e.getKeyCode();
            
            if(code == KeyEvent.VK_W){
                upPressed = false;
            }
            if(code == KeyEvent.VK_S){
                downPressed = false;
            }
            if(code == KeyEvent.VK_A){
                leftPressed = false;
            }
            if(code == KeyEvent.VK_D){
                rightPressed = false;
            }
            if(code == KeyEvent.VK_ENTER){
            enterPressed = false;
            }
            if(code == KeyEvent.VK_SPACE){
            spacePressed = false;
            }
            if(code == KeyEvent.VK_SHIFT){
            shiftPressed = false;
            gp.player.speed = gp.player.defaultSpeed;
            }
        }

        @Override
        public void keyTyped(KeyEvent e) {

        }
        
    }
